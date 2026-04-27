package com.example._1lab.dto.rental;

import com.example._1lab.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RentalResponse(
        Long id,
        LocalDate startDate,
        LocalDate endDate,
        RentalStatus status,
        BigDecimal totalPrice,
        Long customerId,
        String customerEmail,
        Long carId,
        String carPlateNumber
) {
}
