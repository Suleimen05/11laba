package com.example._1lab.dto.car;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CarRequest(
        @NotBlank(message = "Brand is required")
        @Size(max = 80, message = "Brand must be at most 80 characters")
        String brand,

        @NotBlank(message = "Model is required")
        @Size(max = 80, message = "Model must be at most 80 characters")
        String model,

        @NotBlank(message = "Plate number is required")
        @Size(max = 20, message = "Plate number must be at most 20 characters")
        String plateNumber,

        @NotNull(message = "Daily price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Daily price must be positive")
        BigDecimal dailyPrice,

        @NotNull(message = "Availability is required")
        Boolean available,

        @NotNull(message = "Branch id is required")
        Long branchId
) {
}
