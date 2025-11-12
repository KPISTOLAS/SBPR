package com.example.demo.customer.dto;

public record CustomerView(
        Long id,
        String username,
        String email,
        String fullName,
        String gender,
        String phone,
        String address
) {
}

