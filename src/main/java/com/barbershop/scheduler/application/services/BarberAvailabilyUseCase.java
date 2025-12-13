package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.application.dtos.BarberAvailabilyResponse;
import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.exceptions.BarberAvailabilityNotFoundException;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BarberAvailabilyUseCase {
    private final BarberAvailabilyRepository barberAvailabilyRepository;
    private final BarberRepository barberRepository;
    
    public BarberAvailabilyUseCase(BarberAvailabilyRepository barberAvailabilyRepository, BarberRepository barberRepository) {
        this.barberAvailabilyRepository = barberAvailabilyRepository;
        this.barberRepository = barberRepository;
    }

    @Transactional
    public BarberAvailabilyResponse createBarberAvailabily(BarberAvailabilyRequest dto) {
        // Validar se o barbeiro existe
        barberRepository.findById(dto.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(dto.getBarberId()));

        BarberAvailabily barberAvailabily = new BarberAvailabily();
        barberAvailabily.setDayOfWeek(dto.getDayOfWeek());
        barberAvailabily.setStartTime(dto.getStartTime());
        barberAvailabily.setEndTime(dto.getEndTime());
        barberAvailabily.setBarberId(dto.getBarberId());

        barberAvailabily = barberAvailabilyRepository.create(barberAvailabily);
        
        return BarberAvailabilyResponse.fromDomain(barberAvailabily);
    }

    public BarberAvailabilyResponse getById(Long id) {
        BarberAvailabily barberAvailabily = barberAvailabilyRepository.findById(id)
                .orElseThrow(() -> new BarberAvailabilityNotFoundException(id));
        
        return BarberAvailabilyResponse.fromDomain(barberAvailabily);
    }

    public List<BarberAvailabilyResponse> getAll() {
        return barberAvailabilyRepository.findAll()
                .stream()
                .map(BarberAvailabilyResponse::fromDomain)
                .collect(Collectors.toList());
    }

    public List<BarberAvailabilyResponse> getByBarberId(Long barberId) {
        // Validar se o barbeiro existe
        barberRepository.findById(barberId)
                .orElseThrow(() -> new BarberNotFoundException(barberId));
        
        return barberAvailabilyRepository.findByBarberId(barberId)
                .stream()
                .map(BarberAvailabilyResponse::fromDomain)
                .collect(Collectors.toList());
    }

    @Transactional
    public BarberAvailabilyResponse update(Long id, BarberAvailabilyRequest dto) {
        // Validar se a disponibilidade existe
        BarberAvailabily existing = barberAvailabilyRepository.findById(id)
                .orElseThrow(() -> new BarberAvailabilityNotFoundException(id));
        
        // Validar se o barbeiro existe
        barberRepository.findById(dto.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(dto.getBarberId()));

        existing.setDayOfWeek(dto.getDayOfWeek());
        existing.setStartTime(dto.getStartTime());
        existing.setEndTime(dto.getEndTime());
        existing.setBarberId(dto.getBarberId());

        existing = barberAvailabilyRepository.update(existing);
        
        return BarberAvailabilyResponse.fromDomain(existing);
    }

    @Transactional
    public void delete(Long id) {
        barberAvailabilyRepository.findById(id)
                .orElseThrow(() -> new BarberAvailabilityNotFoundException(id));
        
        barberAvailabilyRepository.deleteById(id);
    }
}
