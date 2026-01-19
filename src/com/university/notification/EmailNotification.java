package com.university.notification;

public class EmailNotification extends Notification implements NotificationService {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending Email to " + recipient + ": " + message);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        System.out.println("Email Notification -> " + recipient + ": " + message);
    }
}
