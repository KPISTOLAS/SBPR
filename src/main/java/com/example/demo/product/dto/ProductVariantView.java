package com.example.demo.product.dto;

import java.math.BigDecimal;

public record ProductVariantView(
        Long id,
        String sku,
        BigDecimal price,
        Integer stock
) {
}

