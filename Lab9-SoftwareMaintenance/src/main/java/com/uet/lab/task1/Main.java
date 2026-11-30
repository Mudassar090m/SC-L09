package com.uet.lab.task1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ReportManager manager = new ReportManager(
                new EmailNotifier(),
                List.of(new PdfReportFormatter(), new CsvReportFormatter()));

        List<String> data = List.of("Ali", "Sara", "Usman");

        System.out.println("=== PDF with email ===");
        manager.generate("PDF", data, true);

        System.out.println("\n=== CSV without email ===");
        manager.generate("CSV", data, false);

        System.out.println("\n=== null type (was a NullPointerException before) ===");
        try {
            manager.generate(null, data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== unsupported type ===");
        try {
            manager.generate("XML", data, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
