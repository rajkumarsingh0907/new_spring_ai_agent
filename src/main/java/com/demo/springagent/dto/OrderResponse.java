package com.demo.springagent.dto;

public record OrderResponse(
        String orderId,
        String status,
        String message
) {
}
