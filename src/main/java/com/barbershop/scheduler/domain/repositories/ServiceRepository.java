package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Services;

import java.util.List;
import java.util.Optional;

public interface ServiceRepository {
    Services createService(Services service);
    Optional<Services> findServiceById(Long id);
    List<Services> findAllServices();
    Services updateService(Services service);
    void deleteService(Long id);
}
