package com.example.notification;

public class SMSNotification implements  NotificationService {
    @Override
    public void send(String message) {
        //Simulate SMS API Integeration
        // e.g , call Twilio API , etc

        System.out.println("[SMS] Sending SMS with message : " + message);
    }
}
