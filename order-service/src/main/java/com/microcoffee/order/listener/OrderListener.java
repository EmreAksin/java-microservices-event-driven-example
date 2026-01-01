package com.microcoffee.order.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderListener {

    @RabbitListener(queues = "coffee-orders")
    public void handleOrder(String message) {
        System.out.println("☕ Mutfaktan Haber Var: Yeni sipariş alındı! -> " + message);
        
    }
}