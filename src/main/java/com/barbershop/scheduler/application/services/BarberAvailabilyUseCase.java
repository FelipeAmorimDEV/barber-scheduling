package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BarberAvailabilyUseCase {
    private final BarberAvailabilyRepository barberAvailabilyRepository;
    private final BarberRepository barberRepository;
    public BarberAvailabilyUseCase(BarberAvailabilyRepository barberAvailabilyRepository, BarberRepository barberRepository) {
        this.barberAvailabilyRepository = barberAvailabilyRepository;
        this.barberRepository = barberRepository;
    }

    @Transactional
    public void createBarberAvailabily(BarberAvailabilyRequest dto) {

        Barber barber = barberRepository.findById(dto.getBarberId()).orElseThrow(() -> new BarberNotFoundException(dto.getBarberId()));

        BarberAvailabily barberAvailabily = new BarberAvailabily();

        barberAvailabily.setDayOfWeek(dto.getDayOfWeek());
        barberAvailabily.setStartTime(dto.getStartTime());
        barberAvailabily.setEndTime(dto.getEndTime());
        barberAvailabily.setBarberId(dto.getBarberId());

        barberAvailabilyRepository.create(barberAvailabily);
    }
}
