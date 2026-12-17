package com.banking.utility;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Gives every class the same logger. Log lines go to banking.log in the
 * project folder, so they never mix with the console menu.
 */
public final class AppLogger {

    private static final Logger LOGGER = Logger.getLogger("com.banking");

    // Static initializer block: runs once, the first time AppLogger is used.
    static {
        LOGGER.setUseParentHandlers(false); // keep log lines out of the console
        try {
            FileHandler file = new FileHandler("banking.log", true); // true = append
            file.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(file);
        } catch (IOException e) {
            System.out.println("Logging to file is off: " + e.getMessage());
        }
    }

    private AppLogger() {
        // Utility class: no objects needed.
    }

    public static Logger get() {
        return LOGGER;
    }
}