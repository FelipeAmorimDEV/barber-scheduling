package com.barbershop.scheduler.domain.repositories;

import com.barbershop.scheduler.domain.entities.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository {
    Appointment create(Appointment appointment);
    List<Appointment> getAllOnDate(LocalDate date);
}

