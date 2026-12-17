package com.banking;

import java.sql.SQLException;

import java.util.List;


import com.banking.model.Account;
import com.banking.model.Customer;
import java.math.BigDecimal;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Transaction;

public interface BankOperations {

    int createCustomer(String name, String email, String phone) throws SQLException;

    Account createAccount(int customerId, String accountType) throws SQLException;

    Customer findCustomer(int customerId) throws SQLException;

    List<Account> findAccounts(int customerId) throws SQLException;
    
    void deposit(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException;

    // Overloaded: same name, but with a reference.
    void deposit(long accountNumber, BigDecimal amount, String reference)
            throws SQLException, InvalidAccountException;

    void withdraw(long accountNumber, BigDecimal amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException;

    BigDecimal getBalance(long accountNumber)
            throws SQLException, InvalidAccountException;
    String transfer(long fromAccount, long toAccount, BigDecimal amount)
            throws SQLException, InvalidAccountException, InsufficientBalanceException;

    List<Transaction> getTransactions(long accountNumber)
            throws SQLException, InvalidAccountException;

}