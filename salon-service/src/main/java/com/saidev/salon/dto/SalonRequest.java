package com.saidev.salon.dto;

import java.time.LocalTime;

public record SalonRequest(
        String name,
        String address,
        String city,
        String phoneNumber,
        String email,
        Long ownerId,
        LocalTime openTime,
        LocalTime closeTime
) {
}
