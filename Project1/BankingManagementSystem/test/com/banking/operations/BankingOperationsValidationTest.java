package com.banking.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Validation rules that are checked BEFORE the database is used,
 * so these tests need no MySQL connection.
 */
class BankingOperationsValidationTest {

    private final BankingOperations bank = new BankingOperations();

    @ParameterizedTest(name = "deposit of {0} is rejected")
    @ValueSource(strings = {"0", "-1", "-0.01"})
    void depositMustBePositive(String amount) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> bank.deposit(123456789012L, new BigDecimal(amount)));
        assertEquals("Amount must be greater than zero.", e.getMessage());
    }

    @Test
    @DisplayName("Withdrawal of a negative amount is rejected")
    void withdrawalMustBePositive() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.withdraw(123456789012L, new BigDecimal("-50")));
    }

    @Test
    @DisplayName("Transfer to the same account is rejected")
    void transferNeedsTwoDifferentAccounts() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(123456789012L, 123456789012L, new BigDecimal("10")));
        assertEquals("Sender and receiver must be different accounts.", e.getMessage());
    }

    @Test
    @DisplayName("Transfer of zero is rejected")
    void transferMustBePositive() {
        assertThrows(IllegalArgumentException.class,
                () -> bank.transfer(111111111111L, 222222222222L, BigDecimal.ZERO));
    }

    @ParameterizedTest(name = "email \"{0}\" is rejected")
    @ValueSource(strings = {"plainaddress", "no-at-sign.com", "a@b", "@missing.com", "two@@at.com"})
    void badEmailsAreRejected(String email) {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createCustomer("Test User", email, "5550001"));
    }

    @ParameterizedTest(name = "phone \"{0}\" is rejected")
    @ValueSource(strings = {"123", "555-0001", "phone", "1234567890123456"})
    void badPhonesAreRejected(String phone) {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createCustomer("Test User", "test@gmail.com", phone));
    }

    @ParameterizedTest(name = "name \"{0}\" is rejected")
    @ValueSource(strings = {"", "A", "R2D2"})
    void badNamesAreRejected(String name) {
        assertThrows(IllegalArgumentException.class,
                () -> bank.createCustomer(name, "test@gmail.com", "5550001"));
    }

    @Test
    @DisplayName("Unknown account type is rejected")
    void unknownAccountTypeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> bank.createAccount(1, "Gold"));
    }
}