package com.uet.lab.task1;

/** Real implementation (simulated with console output for the lab). */
public class EmailNotifier implements Notifier {

    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending email to " + recipient + ": " + message);
    }
}
