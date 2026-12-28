package com.moosavi.productservice.event;

public record OrderCreatedEvent(String orderId, String productId, Integer quantity) {
    
}
