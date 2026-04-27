package com.example._1lab.dto.rental;

import com.example._1lab.entity.RentalStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RentalRequest(
        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        @NotNull(message = "Status is required")
        RentalStatus status,

        @NotNull(message = "Customer id is required")
        Long customerId,

        @NotNull(message = "Car id is required")
        Long carId
) {
}
