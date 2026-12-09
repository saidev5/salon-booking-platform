package com.saidev.salon.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record SalonRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be at most 100 characters")
        String name,

        String address,

        @NotBlank(message = "City is required")
        String city,

        // Optional: null is allowed, but if present it must match.
        @Pattern(regexp = "^\\+?[0-9][0-9 -]*$",
                message = "Phone number may contain only digits, spaces and dashes, with an optional leading +")
        String phoneNumber,

        // Optional: null is allowed, but if present it must be a valid address.
        @Email(message = "Email must be a valid email address")
        String email,

        @NotNull(message = "Owner id is required")
        @Positive(message = "Owner id must be a positive number")
        Long ownerId,

        @NotNull(message = "Open time is required")
        LocalTime openTime,

        @NotNull(message = "Close time is required")
        LocalTime closeTime
) {
}
