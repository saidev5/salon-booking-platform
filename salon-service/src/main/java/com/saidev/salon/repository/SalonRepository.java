package com.saidev.salon.repository;

import com.saidev.salon.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalonRepository extends JpaRepository<Salon, Long> {

    List<Salon> findByOwnerId(Long ownerId);

    List<Salon> findByCityIgnoreCase(String city);
}
