package com.banking.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;

/** Tests the model classes: constructors, getters/setters and polymorphism. */
class AccountTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 11);

    @Test
    @DisplayName("Constructor stores every field")
    void constructorStoresFields() {
        Account account = new SavingsAccount(123456789012L, 7, new BigDecimal("50.00"), TODAY);

        assertEquals(123456789012L, account.getAccountNumber());
        assertEquals(7, account.getCustomerId());
        assertEquals(new BigDecimal("50.00"), account.getBalance());
        assertEquals(TODAY, account.getCreatedDate());
    }

    @Test
    @DisplayName("Each account type reports its own type (polymorphism)")
    void eachSubclassReportsItsType() {
        List<Account> accounts = Arrays.asList(
                new SavingsAccount(1L, 1, BigDecimal.ZERO, TODAY),
                new CurrentAccount(2L, 1, BigDecimal.ZERO, TODAY));

        assertEquals(Account.SAVINGS, accounts.get(0).getAccountType());
        assertEquals(Account.CURRENT, accounts.get(1).getAccountType());
    }

    @Test
    @DisplayName("Setter changes the balance")
    void setBalanceUpdatesBalance() {
        Account account = new CurrentAccount(1L, 1, BigDecimal.ZERO, TODAY);
        account.setBalance(new BigDecimal("99.99"));
        assertEquals(new BigDecimal("99.99"), account.getBalance());
    }

    @Test
    @DisplayName("Customer keeps its details")
    void customerStoresFields() {
        Customer customer = new Customer(3, "Test User", "test@gmail.com", "5550001");

        assertEquals(3, customer.getCustomerId());
        assertEquals("Test User", customer.getCustomerName());
        assertEquals("test@gmail.com", customer.getEmail());
        assertEquals("5550001", customer.getPhone());
    }

    @Test
    @DisplayName("Custom exceptions keep their message and are checked exceptions")
    void customExceptionsKeepMessage() {
        Exception invalid = new InvalidAccountException("Account 1 does not exist.");
        Exception insufficient = new InsufficientBalanceException("Insufficient balance.");

        assertEquals("Account 1 does not exist.", invalid.getMessage());
        assertEquals("Insufficient balance.", insufficient.getMessage());
        assertFalse(invalid instanceof RuntimeException, "should be a checked exception");
    }
    
    @Test
    @DisplayName("Transaction keeps its details")
    void transactionStoresFields() {
        java.time.LocalDateTime time = java.time.LocalDateTime.of(2026, 12, 11, 6, 48);
        Transaction t = new Transaction(1, 123456789012L, Transaction.DEPOSIT,
                new BigDecimal("1000.00"), "TXN-1", time);

        assertEquals(1, t.getTransactionId());
        assertEquals(123456789012L, t.getAccountNumber());
        assertEquals(Transaction.DEPOSIT, t.getTransactionType());
        assertEquals(new BigDecimal("1000.00"), t.getAmount());
        assertEquals("TXN-1", t.getTransactionReference());
        assertEquals(time, t.getTransactionDate());
    }
}