package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Appointment;

public interface AppointmentRepository {
    Appointment create(Appointment appointment);
}

