package com.saidev.salon.controller;

import com.saidev.salon.dto.SalonRequest;
import com.saidev.salon.dto.SalonResponse;
import com.saidev.salon.service.SalonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
public class SalonController {

    private final SalonService salonService;

    public SalonController(SalonService salonService) {
        this.salonService = salonService;
    }

    @PostMapping
    public ResponseEntity<SalonResponse> createSalon(@Valid @RequestBody SalonRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salonService.createSalon(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalonResponse> getSalonById(@PathVariable Long id) {
        return ResponseEntity.ok(salonService.getSalonById(id));
    }

    @GetMapping
    public ResponseEntity<List<SalonResponse>> getAllSalons() {
        return ResponseEntity.ok(salonService.getAllSalons());
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<SalonResponse>> getSalonsByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(salonService.getSalonsByOwner(ownerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalonResponse> updateSalon(@PathVariable Long id, @Valid @RequestBody SalonRequest request) {
        return ResponseEntity.ok(salonService.updateSalon(id, request));
    }
}
