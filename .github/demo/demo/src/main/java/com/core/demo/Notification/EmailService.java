package com.core.demo.Notification;

public class EmailService implements NotificationService {

    @Override
    public void sendNotification(){
        System.out.println("Email Sent");
    }
}
