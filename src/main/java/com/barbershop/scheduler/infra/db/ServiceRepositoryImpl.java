package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.Services;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import com.barbershop.scheduler.infra.db.models.ServiceModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ServiceRepositoryImpl implements ServiceRepository {
    private final ServiceRepositoryJPA serviceRepository;

    public ServiceRepositoryImpl(ServiceRepositoryJPA serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public Services createService(Services service) {
        ServiceModel model = ServiceModel.fromDomain(service);
        model = serviceRepository.save(model);
        return Services.fromModel(model);
    }

    @Override
    public Optional<Services> findServiceById(Long id) {
        return serviceRepository.findById(id)
                .map(Services::fromModel);
    }

    @Override
    public List<Services> findAllServices() {
        return serviceRepository.findAll().stream()
                .map(Services::fromModel)
                .collect(Collectors.toList());
    }

    @Override
    public Services updateService(Services service) {
        ServiceModel existingModel = serviceRepository.findById(service.getId())
                .orElseThrow(() -> new RuntimeException("Service not found"));
        
        existingModel.setName(service.getName());
        existingModel.setDurationMinutes(service.getDurationMinutes());
        existingModel.setPrice(service.getPrice());
        
        ServiceModel updatedModel = serviceRepository.save(existingModel);
        return Services.fromModel(updatedModel);
    }

    @Override
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
