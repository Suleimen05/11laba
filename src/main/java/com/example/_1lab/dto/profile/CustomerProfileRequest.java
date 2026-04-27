package com.example._1lab.dto.profile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CustomerProfileRequest(
        @NotBlank(message = "Driver license number is required")
        @Size(max = 30, message = "Driver license number must be at most 30 characters")
        String driverLicenseNumber,

        @NotBlank(message = "Phone number is required")
        @Size(max = 20, message = "Phone number must be at most 20 characters")
        String phoneNumber,

        @NotBlank(message = "Address is required")
        @Size(max = 200, message = "Address must be at most 200 characters")
        String address,

        @NotNull(message = "Customer id is required")
        Long customerId
) {
}
