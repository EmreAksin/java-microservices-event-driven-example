package com.microcoffee.order.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.microcoffee.order.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OrderListener {

    private final OrderRepository orderRepository;

    @RabbitListener(queues = "coffee-orders")
    public void handleOrder(String orderId) {
        Long id = Long.parseLong(orderId);

        orderRepository.findById(id).ifPresent(order -> {
            order.setStatus("PREPARING");
            orderRepository.save(order);
        });
    }
}