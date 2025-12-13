package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BarberAvailabilyUseCase {
    private final BarberAvailabilyRepository barberAvailabilyRepository;
    public BarberAvailabilyUseCase(BarberAvailabilyRepository barberAvailabilyRepository) {
        this.barberAvailabilyRepository = barberAvailabilyRepository;
    }

    @Transactional
    public void createBarberAvailabily(BarberAvailabilyRequest dto) {
        BarberAvailabily barberAvailabily = new BarberAvailabily();
        barberAvailabily.setDayOfWeek(dto.getDayOfWeek());
        barberAvailabily.setStartTime(dto.getStartTime());
        barberAvailabily.setEndTime(dto.getEndTime());

        barberAvailabilyRepository.create(barberAvailabily);
    }
}
