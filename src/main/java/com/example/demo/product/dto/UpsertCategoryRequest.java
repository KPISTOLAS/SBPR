package com.example.demo.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpsertCategoryRequest(
        @NotBlank @Size(max = 100) String name,
        String description,
        Long parentId,
        String status
) {
}

