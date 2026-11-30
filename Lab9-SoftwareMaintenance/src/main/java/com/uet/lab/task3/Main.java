package com.uet.lab.task3;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        System.out.println("=== Successful payment ===");
        processor.charge("TX-1001", 1500.75);

        System.out.println("\n=== Failing payment (finally still clears context) ===");
        try {
            processor.charge("TX-1002", -20);
        } catch (IllegalArgumentException e) {
            System.out.println("Error handled: " + e.getMessage());
        }
    }
}
