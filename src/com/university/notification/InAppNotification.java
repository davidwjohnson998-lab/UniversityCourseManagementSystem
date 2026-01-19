package com.university.notification;

public class InAppNotification extends Notification implements NotificationService {

    public InAppNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("In-App Notification for " + recipient + ": " + message);
    }

    @Override
    public void notifyUser(String recipient, String message) {
        System.out.println("In-App -> " + recipient + ": " + message);
    }
}
