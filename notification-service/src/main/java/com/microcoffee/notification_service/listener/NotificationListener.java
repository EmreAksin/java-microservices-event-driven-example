package com.microcoffee.notification_service.listener; // Burayı düzelttik

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @RabbitListener(queues = "coffee-orders")
    public void sendNotification(String orderId) {
        // Simulate sending an email
        System.out.println("------------------------------------------------------");
        System.out.println("📧 Notification Service: Sending email for Order ID -> " + orderId);
        System.out.println("------------------------------------------------------");
    }
}