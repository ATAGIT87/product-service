package com.moosavi.productservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.moosavi.productservice.event.OrderCreatedEvent;

@Component
public class OrderEventConsumer {
    
    @KafkaListener(topics = "order-created", groupId = "product-service-group")

    public void consumeOrderEvent(OrderCreatedEvent event) {
        System.out.println("Received order event: " + event);
    }
}

