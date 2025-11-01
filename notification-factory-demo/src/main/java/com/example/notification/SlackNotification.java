package com.example.notification;

public class SlackNotification implements  NotificationService{

    @Override
    public void send(String message) {
        System.out.println("[SLACK] Sending Slack Notification: " + message);
    }
}
