package com.example.demo.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CreateOrderRequest(
        @NotNull Long customerId,
        @NotNull @Valid List<OrderItemRequest> items,
        String status
) {
    public CreateOrderRequest {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
    }
}

