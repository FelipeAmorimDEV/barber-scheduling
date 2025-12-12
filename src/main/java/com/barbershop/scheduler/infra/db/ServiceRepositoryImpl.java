package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.Services;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import com.barbershop.scheduler.infra.db.models.ServiceModel;
import org.springframework.stereotype.Repository;

@Repository
public class ServiceRepositoryImpl implements ServiceRepository {
    private final  ServiceRepositoryJPA serviceRepository;

    public  ServiceRepositoryImpl(ServiceRepositoryJPA serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public Services createService(Services service) {
        ServiceModel model = ServiceModel.fromDomain(service);

        model = serviceRepository.save(model);

        return Services.fromModel(model);
    }
}
