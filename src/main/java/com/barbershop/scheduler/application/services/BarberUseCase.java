package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.BarberRequest;
import com.barbershop.scheduler.application.dtos.BarberResponse;
import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    public BarberResponse getBarberById(Long id) {
        Barber barber = barberRepository.findById(id)
                .orElseThrow(() -> new BarberNotFoundException(id));

        return BarberResponse.fromDomain(barber);
    }

    public List<BarberResponse> getAllBarbers() {
        return barberRepository.findAll()
                .stream()
                .map(BarberResponse::fromDomain)
                .collect(Collectors.toList());
    }

    public BarberResponse updateBarber(Long id, BarberRequest dto) {
        Barber barber = barberRepository.findById(id)
                .orElseThrow(() -> new BarberNotFoundException(id));

        barber.setName(dto.getName());
        barber.setActive(dto.getActive());

        barber = barberRepository.update(barber);

        return BarberResponse.fromDomain(barber);
    }

    public void deleteBarber(Long id) {
        barberRepository.findById(id)
                .orElseThrow(() -> new BarberNotFoundException(id));

        barberRepository.deleteById(id);
    }
}
