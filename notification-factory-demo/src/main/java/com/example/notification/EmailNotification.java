package com.example.notification;

public class EmailNotification implements  NotificationService {

    @Override
    public void send(String message) {

        //Simulate email sending logic
        // e.g connect to SMTP server , send email etc
        System.out.println("[EMAIL] sending email with message : " + message);
    }
}
