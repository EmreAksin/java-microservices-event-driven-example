package com.microcoffee.order.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Define the queue name
    @Bean
    public Queue orderQueue() {
        return new Queue("coffee-orders", false);
    }
}