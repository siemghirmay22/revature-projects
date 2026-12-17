package com.banking;

import java.sql.SQLException;

import java.util.List;

import com.banking.model.Account;
import com.banking.model.Customer;
import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;
import java.math.BigDecimal;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import java.time.format.DateTimeFormatter;
import com.banking.model.Transaction;

public class Main {

    private static final BankOperations bank = new BankingOperations();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = InputUtility.readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1: createCustomer(); break;
                    case 2: createAccount(); break;
                    case 3: viewCustomer(); break;
                    case 4: deposit(); break;
                    case 5: withdraw(); break;
                    case 6: checkBalance(); break;
                    case 7: transfer(); break;
                    case 8: viewHistory(); break;
                    case 9:
                        System.out.println("Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Enter 1 to 9.");
                }
            }   catch (IllegalArgumentException | InvalidAccountException | InsufficientBalanceException e)  {
                System.out.println("Error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void createCustomer() throws SQLException {
        String name = InputUtility.readText("Customer name: ");
        String email = InputUtility.readText("Email: ");
        String phone = InputUtility.readText("Phone: ");

        int id = bank.createCustomer(name, email, phone);
        System.out.println("Customer created. Customer ID: " + id);
    }

    private static void createAccount() throws SQLException {
        int customerId = InputUtility.readInt("Customer ID: ");
        int type = InputUtility.readInt("Account type (1 = Savings, 2 = Current): ");

        if (type != 1 && type != 2) {
            throw new IllegalArgumentException("Account type must be 1 or 2.");
        }

        Account account = bank.createAccount(customerId, type == 1 ? Account.SAVINGS : Account.CURRENT);
        System.out.println("Account created. Account number: " + account.getAccountNumber());
    }

    private static void viewCustomer() throws SQLException {
        int customerId = InputUtility.readInt("Customer ID: ");
        Customer customer = bank.findCustomer(customerId);

        System.out.println("Name:  " + customer.getCustomerName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Phone: " + customer.getPhone());

        List<Account> accounts = bank.findAccounts(customerId);
        if (accounts.isEmpty()) {
            System.out.println("No accounts yet.");
        }
        for (Account account : accounts) {
            System.out.println(account.getAccountType() + " account " + account.getAccountNumber()
                    + " | Balance: " + account.getBalance());
        }
    }
    
    private static void deposit() throws SQLException, InvalidAccountException {
        long number = InputUtility.readLong("Account number: ");
        BigDecimal amount = InputUtility.readAmount("Amount to deposit: ");

        bank.deposit(number, amount);
        System.out.println("Deposit successful. New balance: " + bank.getBalance(number));
    }

    private static void withdraw()
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        long number = InputUtility.readLong("Account number: ");
        BigDecimal amount = InputUtility.readAmount("Amount to withdraw: ");

        bank.withdraw(number, amount);
        System.out.println("Withdrawal successful. New balance: " + bank.getBalance(number));
    }

    private static void checkBalance() throws SQLException, InvalidAccountException {
        long number = InputUtility.readLong("Account number: ");
        System.out.println("Current balance: " + bank.getBalance(number));
    }
    
    
    private static void transfer()
            throws SQLException, InvalidAccountException, InsufficientBalanceException {
        long from = InputUtility.readLong("Sender account number: ");
        long to = InputUtility.readLong("Receiver account number: ");
        BigDecimal amount = InputUtility.readAmount("Amount to transfer: ");

        String reference = bank.transfer(from, to, amount);
        System.out.println("Transfer successful. Reference: " + reference);
    }

    private static void viewHistory() throws SQLException, InvalidAccountException {
        long number = InputUtility.readLong("Account number: ");
        List<Transaction> transactions = bank.getTransactions(number);

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        for (Transaction t : transactions) {
            String reference = t.getTransactionReference() == null ? "-" : t.getTransactionReference();
            System.out.printf("%s | %-15s | %10s | %s%n",
                    t.getTransactionDate().format(format), t.getTransactionType(),
                    t.getAmount(), reference);
        }

        System.out.println();
        
        System.out.println("Total deposits:      " + total(transactions, Transaction.DEPOSIT));
        System.out.println("Total withdrawals:   " + total(transactions, Transaction.WITHDRAWAL));
        System.out.println("Total transfers out: " + total(transactions, Transaction.TRANSFER_DEBIT));
        System.out.println("Total transfers in:  " + total(transactions, Transaction.TRANSFER_CREDIT));
    }

    // Stream + lambda: keep one type of transaction and add up the amounts.
    private static BigDecimal total(List<Transaction> transactions, String type) {
        return transactions.stream()
                .filter(t -> t.getTransactionType().equals(type))
                .map(t -> t.getAmount())
                .reduce(new BigDecimal("0.00"), (a, b) -> a.add(b));
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("       BANKING MANAGEMENT SYSTEM");
        System.out.println("====================================");
        System.out.println();
        System.out.println("1. Create Customer");
        System.out.println("2. Create Bank Account");
        System.out.println("3. View Customer Details");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Check Account Balance");
        System.out.println("7. Transfer Money");
        System.out.println("8. View Transaction History");
        System.out.println("9. Exit");
        System.out.println();
    }
}