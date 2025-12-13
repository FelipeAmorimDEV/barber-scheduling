package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Barber;

public interface BarberRepository {
    Barber create(Barber barber);
}
