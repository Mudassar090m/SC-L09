package com.uet.lab.task1;

/** Abstraction over email/SMS/etc. so it can be injected and mocked (fixes Smell 4). */
public interface Notifier {
    void send(String recipient, String message);
}
