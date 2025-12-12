package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.domain.entities.Services;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceUseCase {
    private final ServiceRepository serviceRepository;

    public ServiceUseCase(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public ServiceResponse createService(ServiceRequest dto) {
        Services service = new Services();
        service.setName(dto.getName());
        service.setDurationMinutes(dto.getDurationMinutes());
        service.setPrice(dto.getPrice());

        service = serviceRepository.createService(service);

        return  ServiceResponse.fromDomain(service);
    }
}
