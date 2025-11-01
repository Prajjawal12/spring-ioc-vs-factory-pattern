package com.example.notification;

import java.util.Scanner;

public class NotificationApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==== ====== Notification Sender Application ======= =====");

        System.out.println("Enter the notification type (email / sms / push):");
        String type = scanner.nextLine();

        System.out.println("Enter message to send: ");
        String message = scanner.nextLine();

        try {
            NotificationService service = NotificationFactory.createNotification(type);
            service.send(message);
        }catch(IllegalArgumentException e) {
            System.out.println("Error : " + e.getMessage());
        }

        scanner.close();
    }
}
