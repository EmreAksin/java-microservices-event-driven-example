package com.microcoffee.order.controller;

import java.util.List;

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

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        order.setOrderTime(java.time.LocalDateTime.now());
        order.setStatus("RECEIVED");
        
        return orderRepository.save(order);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}