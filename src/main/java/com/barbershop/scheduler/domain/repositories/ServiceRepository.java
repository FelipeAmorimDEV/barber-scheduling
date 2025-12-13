package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Services;

public interface ServiceRepository {
    Services createService(Services service);
}
