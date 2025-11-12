package com.example.demo.order.dto;

import java.math.BigDecimal;

public record OrderItemView(
        Long id,
        Long productVariantId,
        String sku,
        String productTitle,
        int quantity,
        BigDecimal price
) {
}

