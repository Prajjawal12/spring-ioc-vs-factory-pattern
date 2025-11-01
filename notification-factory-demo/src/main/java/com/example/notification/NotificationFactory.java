package com.example.notification;
/*
* Factory class responsible for creating NotificationService instances based on the provided type identifier
* */
public class NotificationFactory {

    public static NotificationService createNotification(String type) {
        if(type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Notification type cannot be null or empty!!!");
        }

        if(type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        }else if(type.equalsIgnoreCase("sms")) {
            return new SMSNotification();
        }else if(type.equalsIgnoreCase("push")) {
            return new PushNotification();
        }else if(type.equalsIgnoreCase("slack")) {
            return new SlackNotification();
        }
        else {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
