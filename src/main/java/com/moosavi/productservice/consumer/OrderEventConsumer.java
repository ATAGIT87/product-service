package com.moosavi.productservice.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.moosavi.productservice.event.OrderCreateEvent;

@Component
public class OrderEventConsumer {
    
    @KafkaListener(topics = "order-created", groupId = "product-service-group")

    public void consumeOrderEvent(OrderCreateEvent event) {
        System.out.println("Received order event: " + event);
    }
}

