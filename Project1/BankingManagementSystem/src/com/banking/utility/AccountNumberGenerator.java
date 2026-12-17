package com.banking.utility;

import java.util.Random;

/**
 * Creates random 12-digit account numbers.
 * BankingOperations checks each one against the database so no number is used twice.
 */
public final class AccountNumberGenerator {

    private static final long SMALLEST = 100_000_000_000L; // smallest 12-digit number
    private static final long RANGE = 900_000_000_000L;    // how many 12-digit numbers exist
    private static final Random RANDOM = new Random();

    private AccountNumberGenerator() {
        // Utility class: no objects needed.
    }

    /** @return a number from 100000000000 to 999999999999 */
    public static long generate() {
        return SMALLEST + (long) (RANDOM.nextDouble() * RANGE);
    }
}