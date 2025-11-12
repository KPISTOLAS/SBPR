package com.example.demo.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank String title,
        Long brandId,
        Long categoryId,
        String description,
        @NotNull @PositiveOrZero BigDecimal originalPrice,
        @PositiveOrZero BigDecimal salePrice,
        String thumbnail,
        String status
) {
}

