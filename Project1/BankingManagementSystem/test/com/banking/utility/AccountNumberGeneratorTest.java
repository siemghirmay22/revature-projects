package com.banking.utility;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests the automatic account number generator. */
class AccountNumberGeneratorTest {

    @Test
    @DisplayName("Every number has exactly 12 digits")
    void numbersHaveTwelveDigits() {
        for (int i = 0; i < 10_000; i++) {
            long number = AccountNumberGenerator.generate();
            assertEquals(12, String.valueOf(number).length(), "bad number: " + number);
        }
    }

    @Test
    @DisplayName("Numbers are random, not repeated")
    void numbersAreDifferent() {
        Set<Long> numbers = new HashSet<>(); // a Set keeps only unique values
        for (int i = 0; i < 1_000; i++) {
            numbers.add(AccountNumberGenerator.generate());
        }
        assertTrue(numbers.size() > 990, "too many repeats: " + numbers.size() + " unique of 1000");
    }
}