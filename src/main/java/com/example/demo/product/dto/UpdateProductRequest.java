package com.example.demo.product.dto;

import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record UpdateProductRequest(
        String title,
        Long brandId,
        Long categoryId,
        String description,
        @PositiveOrZero BigDecimal originalPrice,
        @PositiveOrZero BigDecimal salePrice,
        String thumbnail,
        String status
) {
}

