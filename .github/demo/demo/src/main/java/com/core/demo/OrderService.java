package com.core.demo;

import com.core.demo.Notification.EmailService;
import com.core.demo.Notification.NotificationService;

public class OrderService {

    NotificationService notification ;
    public OrderService (NotificationService notification) {
        this. notification = notification;

    }
    public void order(){

        System.out.println("Order Placed");
        notification.sendNotification();
    }
}
