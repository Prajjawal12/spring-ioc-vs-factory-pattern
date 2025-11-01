package com.example.notification;

public class PushNotification implements NotificationService {

    @Override
    public void send(String message) {
        // Simulate push notification logic

        System.out.println("[PUSH] Sending push notifications with message: " + message);
    }
}
