package com.example.notificationservice.service;


import org.springframework.stereotype.Service;

@Service("emailNotification")
public class EmailNotification implements  NotificationService {

    public EmailNotification() {
        System.out.println("Email Notifications Bean Created");
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("[EMAIL] sending message to client via emaikl : " + message);
    }
}
