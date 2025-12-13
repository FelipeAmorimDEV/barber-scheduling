package com.barbershop.scheduler.domain.repositories;


import com.barbershop.scheduler.domain.entities.BarberAvailabily;

import java.util.List;
import java.util.Optional;

public interface BarberAvailabilyRepository {
    BarberAvailabily create(BarberAvailabily barberAvailabily);
    Optional<BarberAvailabily> findById(Long id);
    Optional<BarberAvailabily> findByBarberIdAndDate(Long id, String date);
    List<BarberAvailabily> findAll();
    List<BarberAvailabily> findByBarberId(Long barberId);
    BarberAvailabily update(BarberAvailabily barberAvailabily);
    void deleteById(Long id);
}
