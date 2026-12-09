package com.saidev.salon.mapper;

import com.saidev.salon.dto.SalonRequest;
import com.saidev.salon.dto.SalonResponse;
import com.saidev.salon.entity.Salon;
import org.springframework.stereotype.Component;

@Component
public class SalonMapper {

    public Salon toEntity(SalonRequest request) {
        return Salon.builder()
                .name(request.name())
                .address(request.address())
                .city(request.city())
                .phoneNumber(request.phoneNumber())
                .email(request.email())
                .ownerId(request.ownerId())
                .openTime(request.openTime())
                .closeTime(request.closeTime())
                .build();
    }

    // Copies request fields onto an existing (managed) entity, leaving id and timestamps untouched.
    public void updateEntity(Salon salon, SalonRequest request) {
        salon.setName(request.name());
        salon.setAddress(request.address());
        salon.setCity(request.city());
        salon.setPhoneNumber(request.phoneNumber());
        salon.setEmail(request.email());
        salon.setOwnerId(request.ownerId());
        salon.setOpenTime(request.openTime());
        salon.setCloseTime(request.closeTime());
    }

    public SalonResponse toResponse(Salon salon) {
        return new SalonResponse(
                salon.getId(),
                salon.getName(),
                salon.getAddress(),
                salon.getCity(),
                salon.getPhoneNumber(),
                salon.getEmail(),
                salon.getOwnerId(),
                salon.getOpenTime(),
                salon.getCloseTime(),
                salon.getCreatedAt(),
                salon.getUpdatedAt()
        );
    }
}
