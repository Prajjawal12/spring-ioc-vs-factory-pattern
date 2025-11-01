package com.example.notificationservice.service;

import org.springframework.stereotype.Service;

@Service("smsNotification")
public class SMSNotification implements  NotificationService{
    public SMSNotification() {
        System.out.println(" SMSNotification Bean Created");
    }
    @Override
    public void sendMessage(String message) {
        System.out.println("[SMS] Sending notification via SMS method: " + message);
    }
}
