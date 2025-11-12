package com.example.demo.product.dto;

import java.math.BigDecimal;

public record ProductView(
        Long id,
        String title,
        String brand,
        String category,
        String description,
        BigDecimal originalPrice,
        BigDecimal salePrice,
        String thumbnail,
        String status
) {
}

