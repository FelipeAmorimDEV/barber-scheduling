package com.barbershop.scheduler.domain.exceptions;

public class BarberAvailabilityNotFoundException extends RuntimeException {
    public BarberAvailabilityNotFoundException(Long id) {
        super("Barber availability not found with id: " + id);
    }
}

