package com.uet.lab.task2;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Valid transfer ---");
        BankTransfer ok = new BankTransfer("ACC-001", "ACC-002", new BigDecimal("2500.00"));
        System.out.println("Created: " + ok);

        System.out.println("\n--- 2. Negative amount ---");
        try {
            new BankTransfer("ACC-001", "ACC-002", new BigDecimal("-50"));
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("\n--- 3. Null account ---");
        try {
            new BankTransfer(null, "ACC-002", new BigDecimal("100"));
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }

        System.out.println("\n--- 4. Zero amount ---");
        try {
            new BankTransfer("ACC-001", "ACC-002", BigDecimal.ZERO);
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }
    }
}
