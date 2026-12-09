package com.saidev.salon.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;

public record SalonResponse(
        Long id,
        String name,
        String address,
        String city,
        String phoneNumber,
        String email,
        Long ownerId,
        LocalTime openTime,
        LocalTime closeTime,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
