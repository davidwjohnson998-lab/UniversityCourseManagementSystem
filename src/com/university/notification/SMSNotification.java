package com.university.notification;

public class SMSNotification extends Notification implements NotificationService {

    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        System.out.println("SMS Notification -> " + recipient + ": " + message);
    }
}
