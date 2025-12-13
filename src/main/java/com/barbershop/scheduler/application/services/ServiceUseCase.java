package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.domain.entities.Services;
import com.barbershop.scheduler.domain.exceptions.ServiceNotFoundException;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

        return ServiceResponse.fromDomain(service);
    }

    public ServiceResponse getServiceById(Long id) {
        Services service = serviceRepository.findServiceById(id)
                .orElseThrow(() -> new ServiceNotFoundException(id));

        return ServiceResponse.fromDomain(service);
    }

    public List<ServiceResponse> getAllServices() {
        return serviceRepository.findAllServices().stream()
                .map(ServiceResponse::fromDomain)
                .collect(Collectors.toList());
    }

    @Transactional
    public ServiceResponse updateService(Long id, ServiceRequest dto) {
        Services existingService = serviceRepository.findServiceById(id)
                .orElseThrow(() -> new ServiceNotFoundException(id));

        existingService.setName(dto.getName());
        existingService.setDurationMinutes(dto.getDurationMinutes());
        existingService.setPrice(dto.getPrice());

        Services updatedService = serviceRepository.updateService(existingService);

        return ServiceResponse.fromDomain(updatedService);
    }

    public void deleteService(Long id) {
        if (!serviceRepository.findServiceById(id).isPresent()) {
            throw new ServiceNotFoundException(id);
        }

        serviceRepository.deleteService(id);
    }
}
