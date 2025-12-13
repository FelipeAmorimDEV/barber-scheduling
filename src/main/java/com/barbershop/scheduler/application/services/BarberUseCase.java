package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.BarberRequest;
import com.barbershop.scheduler.application.dtos.BarberResponse;
import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import org.springframework.stereotype.Service;

@Service
public class BarberUseCase {

    private final BarberRepository barberRepository;

    public BarberUseCase(BarberRepository barberRepository) {
        this.barberRepository = barberRepository;
    }

    public BarberResponse createBarber(BarberRequest dto) {
        Barber barber = new Barber();

        barber.setName(dto.getName());
        barber.setActive(dto.getActive());

        barber = barberRepository.create(barber);

        return BarberResponse.fromDomain(barber);
    }
}
