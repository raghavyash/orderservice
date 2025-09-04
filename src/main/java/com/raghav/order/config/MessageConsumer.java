package com.raghav.order.config;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @KafkaListener(topics = "orderservice-topic", groupId = "order-service-id")
    public void listen(String message) {
        System.out.println("Received message: " + message);
    }
}
