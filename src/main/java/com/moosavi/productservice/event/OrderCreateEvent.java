package com.moosavi.productservice.event;

public record OrderCreateEvent(String orderId, String productId, Integer quantity) {
    
}
