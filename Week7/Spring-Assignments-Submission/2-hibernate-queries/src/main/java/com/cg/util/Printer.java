package com.cg.util;

import java.util.List;

public class Printer {
    public static void print(String title, List<?> rows) {
        System.out.println("\n--- " + title + " ---");
        rows.forEach(System.out::println);
    }
}
