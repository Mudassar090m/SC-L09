package com.uet.lab.task3;

/** Simulates SLF4J MDC trace tracking with plain console output. */
public class PaymentProcessor {

    public void charge(String txId, double amount) {
        // MDC.put("TraceID", txId) would go here in real SLF4J code
        System.out.println("[TraceID: " + txId + "] Processing payment...");
        try {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid amount: " + amount);
            }
            System.out.println("[TraceID: " + txId + "] Charged amount: " + amount);
            System.out.println("[TraceID: " + txId + "] Payment successful");
        } finally {
            // MDC.clear() - always runs, so the trace ID never leaks to the next
            // request handled by this (pooled) thread
            System.out.println("[TraceID: " + txId + "] Context Cleared");
        }
    }
}
