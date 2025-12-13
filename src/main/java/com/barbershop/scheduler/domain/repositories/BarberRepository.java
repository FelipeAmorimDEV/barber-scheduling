package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Barber;

import java.util.List;
import java.util.Optional;

public interface BarberRepository {
    Barber create(Barber barber);
    Optional<Barber> findById(Long id);
    List<Barber> findAll();
    Barber update(Barber barber);
    void deleteById(Long id);
}
