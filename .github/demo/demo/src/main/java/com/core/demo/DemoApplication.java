package com.core.demo;
import com.core.demo.Notification.EmailService;
import com.core.demo.Notification.NotificationService;

import javax.management.Notification;

public class DemoApplication {

	public static void main(String[] args) {


		System.out.println("Hello Dhruv");

		NotificationService notification = new EmailService();
		OrderService orderService = new OrderService(notification);
		orderService.order();
	}

}
