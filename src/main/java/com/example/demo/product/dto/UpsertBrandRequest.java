package com.example.demo.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpsertBrandRequest(
        @NotBlank @Size(max = 50) String name
) {
}

