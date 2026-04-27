package com.example._1lab.dto.customer;

public record CustomerResponse(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
