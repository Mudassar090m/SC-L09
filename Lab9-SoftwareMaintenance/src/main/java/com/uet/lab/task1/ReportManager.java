package com.uet.lab.task1;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Refactored ReportManager - all 4 code smells removed. */
public class ReportManager {

    private static final String ADMIN_EMAIL = "admin@company.com";

    private final Map<String, ReportFormatter> formatters = new HashMap<>();
    private final Notifier notifier;

    /** Smell 4 fix: dependencies are injected through the constructor. */
    public ReportManager(Notifier notifier, List<ReportFormatter> availableFormatters) {
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
        Objects.requireNonNull(availableFormatters, "availableFormatters must not be null");
        for (ReportFormatter f : availableFormatters) {
            formatters.put(f.formatName().toUpperCase(Locale.ROOT), f);
        }
    }

    public void generate(String type, List<String> data, boolean sendEmail) {
        // Smell 2 fix: null-safe validation instead of type.equals(...)
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Report type must not be null or blank");
        }
        Objects.requireNonNull(data, "data must not be null");

        // Smell 3 fix: lookup by interface instead of if / else-if chain
        ReportFormatter formatter = formatters.get(type.toUpperCase(Locale.ROOT));
        if (formatter == null) {
            throw new IllegalArgumentException("Unsupported report type: " + type);
        }

        String output = formatter.format(data); // Smell 1 fixed inside formatter (String.join)
        System.out.println("Writing " + formatter.formatName() + ": " + output);

        if (sendEmail) {
            notifier.send(ADMIN_EMAIL, output);
        }
    }
}
