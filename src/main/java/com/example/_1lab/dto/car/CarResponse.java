package com.example._1lab.dto.car;

import java.math.BigDecimal;

public record CarResponse(
        Long id,
        String brand,
        String model,
        String plateNumber,
        BigDecimal dailyPrice,
        boolean available,
        Long branchId,
        String branchName
) {
}
