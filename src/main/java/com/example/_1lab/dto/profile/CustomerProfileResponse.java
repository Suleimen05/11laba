package com.example._1lab.dto.profile;

public record CustomerProfileResponse(
        Long id,
        String driverLicenseNumber,
        String phoneNumber,
        String address,
        Long customerId
) {
}
