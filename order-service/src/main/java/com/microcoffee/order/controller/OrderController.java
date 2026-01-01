package com.microcoffee.order.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microcoffee.order.model.Order;
import com.microcoffee.order.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        order.setOrderTime(LocalDateTime.now());
        order.setStatus("RECEIVED");
        
        Order savedOrder = orderRepository.save(order);

        // Send message to RabbitMQ
        rabbitTemplate.convertAndSend("coffee-orders", "New Order ID: " + savedOrder.getId());

        return savedOrder;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}