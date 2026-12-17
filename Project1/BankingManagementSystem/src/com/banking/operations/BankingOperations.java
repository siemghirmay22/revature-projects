package com.banking.operations;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.utility.AccountNumberGenerator;
import com.banking.utility.AppLogger;

/**
 * Implements BankOperations with JDBC: validates input, runs SQL on MySQL,
 * and uses commit/rollback so money is never half-moved.
 */
public class BankingOperations implements BankOperations {

    private static final Logger LOG = AppLogger.get();
    private static final DateTimeFormatter REFERENCE_TIME = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    // ===== Customers =====

    @Override
    public int createCustomer(String name, String email, String phone) throws SQLException {
        validateCustomer(name, email, phone);

        try (Connection con = DBConnection.getConnection()) {
            if (emailExists(con, email)) {
                throw new IllegalArgumentException("That email is already registered.");
            }

            String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.executeUpdate();

                // MySQL creates the customer ID, so ask what it was.
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    int customerId = keys.getInt(1);
                    LOG.info("Created customer " + customerId);
                    return customerId;
                }
            }
        }
    }

    @Override
    public Customer findCustomer(int customerId) throws SQLException {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new IllegalArgumentException("No customer found with ID " + customerId + ".");
                }
                return new Customer(rs.getInt("customer_id"), rs.getString("customer_name"),
                        rs.getString("email"), rs.getString("phone"));
            }
        }
    }

    // ===== Accounts =====

    @Override
    public Account createAccount(int customerId, String accountType) throws SQLException {
        if (!Account.SAVINGS.equals(accountType) && !Account.CURRENT.equals(accountType)) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
        findCustomer(customerId); // stops here if the customer does not exist

        try (Connection con = DBConnection.getConnection()) {
            // Keep generating until the number is not already in use.
            long accountNumber = AccountNumberGenerator.generate();
            while (accountExists(con, accountNumber)) {
                accountNumber = AccountNumberGenerator.generate();
            }

            Account account = buildAccount(accountType, accountNumber, customerId,
                    BigDecimal.ZERO, LocalDate.now());

            String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) "
                    + "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setLong(1, account.getAccountNumber());
                ps.setInt(2, account.getCustomerId());
                ps.setString(3, account.getAccountType());
                ps.setBigDecimal(4, account.getBalance());
                ps.setDate(5, Date.valueOf(account.getCreatedDate()));
                ps.executeUpdate();
            }
            LOG.info("Created " + accountType + " account " + accountNumber + " for customer " + customerId);
            return account;
        }
    }

    @Override
    public List<Account> findAccounts(int customerId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        List<Account> accounts = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    accounts.add(readAccount(rs));
                }
            }
        }
        return accounts;
    }

    @Override
    public BigDecimal getBalance(long accountNumber) throws SQLException, InvalidAccountException {
        try (Connection con = DBConnection.getConnection()) {
            return loadAccount(con, accountNumber).getBalance();
        }
    }

    // ===== Money movements =====

    @Override
    public void deposit(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException {
        deposit(accountNumber, amount, null);
    }

    @Override
    public void deposit(long accountNumber, BigDecimal amount, String reference)
            throws SQLException, InvalidAccountException {
        requirePositive(amount);

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // save nothing until commit()
            try {
                loadAccount(con, accountNumber);
                changeBalance(con, accountNumber, amount);
                recordTransaction(con, accountNumber, Transaction.DEPOSIT, amount, reference);
                con.commit();
                LOG.info("Deposited " + amount + " into " + accountNumber);
            } catch (SQLException | InvalidAccountException | RuntimeException e) {
                con.rollback();
                LOG.warning("Deposit into " + accountNumber + " rolled back: " + e.getMessage());
                throw e;
            }
        }
    }

    @Override
    public void withdraw(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        requirePositive(amount);

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                Account account = loadAccount(con, accountNumber);
                requireBalance(account, amount);
                changeBalance(con, accountNumber, amount.negate());
                recordTransaction(con, accountNumber, Transaction.WITHDRAWAL, amount, null);
                con.commit();
                LOG.info("Withdrew " + amount + " from " + accountNumber);
            } catch (SQLException | InvalidAccountException | InsufficientBalanceException | RuntimeException e) {
                con.rollback();
                LOG.warning("Withdrawal from " + accountNumber + " rolled back: " + e.getMessage());
                throw e;
            }
        }
    }

    @Override
    public String transfer(long fromAccount, long toAccount, BigDecimal amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        requirePositive(amount);
        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Sender and receiver must be different accounts.");
        }

        // Example: TXN-20261211064836123-550532672012
        String reference = "TXN-" + LocalDateTime.now().format(REFERENCE_TIME) + "-" + fromAccount;

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                // Both accounts must exist, and the sender must have enough money.
                Account sender = loadAccount(con, fromAccount);
                loadAccount(con, toAccount);
                requireBalance(sender, amount);

                // Four changes: all are saved, or none are.
                changeBalance(con, fromAccount, amount.negate());
                changeBalance(con, toAccount, amount);
                recordTransaction(con, fromAccount, Transaction.TRANSFER_DEBIT, amount, reference);
                recordTransaction(con, toAccount, Transaction.TRANSFER_CREDIT, amount, reference);

                con.commit();
                LOG.info("Transferred " + amount + " from " + fromAccount + " to " + toAccount
                        + " (" + reference + ")");
                return reference;
            } catch (SQLException | InvalidAccountException | InsufficientBalanceException | RuntimeException e) {
                con.rollback();
                LOG.warning("Transfer " + reference + " rolled back: " + e.getMessage());
                throw e;
            }
        }
    }

    // ===== Transaction history =====

    @Override
    public List<Transaction> getTransactions(long accountNumber)
            throws SQLException, InvalidAccountException {
        String sql = "SELECT t.* FROM transactions t "
                + "JOIN accounts a ON t.account_number = a.account_number "
                + "WHERE a.account_number = ? "
                + "ORDER BY t.transaction_date, t.transaction_id";
        List<Transaction> transactions = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            loadAccount(con, accountNumber); // stops here if the account does not exist

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setLong(1, accountNumber);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        transactions.add(new Transaction(
                                rs.getInt("transaction_id"),
                                rs.getLong("account_number"),
                                rs.getString("transaction_type"),
                                rs.getBigDecimal("amount"),
                                rs.getString("transaction_reference"),
                                rs.getTimestamp("transaction_date").toLocalDateTime()));
                    }
                }
            }
        }
        return transactions;
    }

    // ===== Validation helpers =====

    /** Checks the customer's fields before anything touches the database. */
    private void validateCustomer(String name, String email, String phone) {
        if (name == null || !name.matches("[A-Za-z .'-]{2,100}")) {
            throw new IllegalArgumentException("Name must be 2 to 100 letters (spaces, . ' - allowed).");
        }
        if (email == null || email.length() > 100 || !email.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) {
            throw new IllegalArgumentException("Email must look like name@example.com.");
        }
        if (phone == null || !phone.matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Phone must be 7 to 15 digits, with no spaces or symbols.");
        }
    }

    private void requirePositive(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    private void requireBalance(Account account, BigDecimal amount) throws InsufficientBalanceException {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Available: " + account.getBalance());
        }
    }

    // ===== JDBC helpers =====

    private boolean emailExists(Connection con, String email) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("SELECT 1 FROM customers WHERE email = ?")) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private boolean accountExists(Connection con, long accountNumber) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("SELECT 1 FROM accounts WHERE account_number = ?")) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /**
     * Reads one account. FOR UPDATE locks its row until commit or rollback,
     * so two transfers can't spend the same balance at once.
     */
    private Account loadAccount(Connection con, long accountNumber)
            throws SQLException, InvalidAccountException {
        String sql = "SELECT * FROM accounts WHERE account_number = ? FOR UPDATE";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new InvalidAccountException("Account " + accountNumber + " does not exist.");
                }
                return readAccount(rs);
            }
        }
    }

    /** Adds the change to the balance; a negative change takes money out. */
    private void changeBalance(Connection con, long accountNumber, BigDecimal change) throws SQLException {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBigDecimal(1, change);
            ps.setLong(2, accountNumber);
            ps.executeUpdate();
        }
    }

    private void recordTransaction(Connection con, long accountNumber, String type,
                                   BigDecimal amount, String reference) throws SQLException {
        String sql = "INSERT INTO transactions "
                + "(account_number, transaction_type, amount, transaction_reference) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNumber);
            ps.setString(2, type);
            ps.setBigDecimal(3, amount);
            ps.setString(4, reference);
            ps.executeUpdate();
        }
    }

    /** Turns one row of the accounts table into a SavingsAccount or CurrentAccount. */
    private Account readAccount(ResultSet rs) throws SQLException {
        return buildAccount(rs.getString("account_type"), rs.getLong("account_number"),
                rs.getInt("customer_id"), rs.getBigDecimal("balance"),
                rs.getDate("created_date").toLocalDate());
    }

    private Account buildAccount(String type, long number, int customerId,
                                 BigDecimal balance, LocalDate createdDate) {
        if (Account.SAVINGS.equals(type)) {
            return new SavingsAccount(number, customerId, balance, createdDate);
        }
        return new CurrentAccount(number, customerId, balance, createdDate);
    }
}