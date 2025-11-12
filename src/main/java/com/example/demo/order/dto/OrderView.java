package com.example.demo.order.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderView(
        Long id,
        Long customerId,
        String customerName,
        Instant orderDate,
        String status,
        BigDecimal totalPrice,
        List<OrderItemView> items
) {
}

