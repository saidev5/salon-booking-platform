package com.saidev.salon.service;

import com.saidev.salon.dto.SalonRequest;
import com.saidev.salon.dto.SalonResponse;
import com.saidev.salon.entity.Salon;
import com.saidev.salon.exception.SalonNotFoundException;
import com.saidev.salon.mapper.SalonMapper;
import com.saidev.salon.repository.SalonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SalonService {

    private final SalonRepository salonRepository;
    private final SalonMapper salonMapper;

    public SalonService(SalonRepository salonRepository, SalonMapper salonMapper) {
        this.salonRepository = salonRepository;
        this.salonMapper = salonMapper;
    }

    @Transactional
    public SalonResponse createSalon(SalonRequest request) {
        validateHours(request);
        Salon saved = salonRepository.save(salonMapper.toEntity(request));
        return salonMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public SalonResponse getSalonById(Long id) {
        return salonMapper.toResponse(findSalon(id));
    }

    @Transactional(readOnly = true)
    public List<SalonResponse> getAllSalons() {
        return salonRepository.findAll().stream()
                .map(salonMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SalonResponse> getSalonsByOwner(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId).stream()
                .map(salonMapper::toResponse)
                .toList();
    }

    @Transactional
    public SalonResponse updateSalon(Long id, SalonRequest request) {
        validateHours(request);
        Salon salon = findSalon(id);
        salonMapper.updateEntity(salon, request);
        // saveAndFlush so @UpdateTimestamp is applied before we build the response.
        return salonMapper.toResponse(salonRepository.saveAndFlush(salon));
    }

    private Salon findSalon(Long id) {
        return salonRepository.findById(id)
                .orElseThrow(() -> new SalonNotFoundException(id));
    }

    // Nulls are rejected by @NotNull on SalonRequest; this guard keeps the service safe if called directly.
    private void validateHours(SalonRequest request) {
        if (request.openTime() != null && request.closeTime() != null
                && !request.openTime().isBefore(request.closeTime())) {
            throw new IllegalArgumentException("openTime must be before closeTime");
        }
    }
}
