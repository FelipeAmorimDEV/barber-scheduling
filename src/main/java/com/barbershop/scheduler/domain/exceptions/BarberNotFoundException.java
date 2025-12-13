package com.barbershop.scheduler.domain.exceptions;

public class BarberNotFoundException extends RuntimeException {
    public BarberNotFoundException(Long id) {
        super("Barber not found with id: " + id);
    }
}

