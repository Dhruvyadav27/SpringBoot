package com.core.demo.Notification;

public class SmsService implements NotificationService {

    @Override
    public void sendNotification(){
        System.out.println("SMS Sent");
    }
    
}
