package com.saidev.salon.exception;

public class SalonNotFoundException extends RuntimeException {

    public SalonNotFoundException(Long id) {
        super("Salon not found with id: " + id);
    }
}
