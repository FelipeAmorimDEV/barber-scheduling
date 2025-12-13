package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.AppointmentRequest;
import com.barbershop.scheduler.application.dtos.AppointmentResponse;
import com.barbershop.scheduler.domain.entities.Appointment;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.exceptions.ServiceNotFoundException;
import com.barbershop.scheduler.domain.repositories.AppointmentRepository;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AppointmentUseCase {
    
    private final AppointmentRepository appointmentRepository;
    private final BarberRepository barberRepository;
    private final ServiceRepository serviceRepository;

    public AppointmentUseCase(
            AppointmentRepository appointmentRepository,
            BarberRepository barberRepository,
            ServiceRepository serviceRepository) {
        this.appointmentRepository = appointmentRepository;
        this.barberRepository = barberRepository;
        this.serviceRepository = serviceRepository;
    }

    @Transactional
    public AppointmentResponse createAppointment(AppointmentRequest dto) {
        // Validar se o barbeiro existe
        barberRepository.findById(dto.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(dto.getBarberId()));
        
        // Validar se o serviço existe
        serviceRepository.findServiceById(dto.getServiceId())
                .orElseThrow(() -> new ServiceNotFoundException(dto.getServiceId()));

        Appointment appointment = new Appointment();
        appointment.setBarberId(dto.getBarberId());
        appointment.setServiceId(dto.getServiceId());
        appointment.setStartTime(dto.getStartTime());
        appointment.setEndTime(dto.getEndTime());
        appointment.setStatus(dto.getStatus());

        appointment = appointmentRepository.create(appointment);
        
        return AppointmentResponse.fromDomain(appointment);
    }
}

