package com.barbershop.scheduler.application.services;

import com.barbershop.scheduler.application.dtos.AppointmentRequest;
import com.barbershop.scheduler.application.dtos.AppointmentResponse;
import com.barbershop.scheduler.application.dtos.SlotTimeResponse;
import com.barbershop.scheduler.domain.entities.Appointment;
import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.entities.Services;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.exceptions.ServiceNotFoundException;
import com.barbershop.scheduler.domain.repositories.AppointmentRepository;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import com.barbershop.scheduler.domain.repositories.ServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentUseCase {
    
    private final AppointmentRepository appointmentRepository;
    private final BarberRepository barberRepository;
    private final ServiceRepository serviceRepository;
    private final BarberAvailabilyRepository barberAvailabilyRepository;

    public AppointmentUseCase(
            AppointmentRepository appointmentRepository,
            BarberRepository barberRepository,
            ServiceRepository serviceRepository,
            BarberAvailabilyRepository barberAvailabilyRepository
    ) {
        this.appointmentRepository = appointmentRepository;
        this.barberRepository = barberRepository;
        this.serviceRepository = serviceRepository;
        this.barberAvailabilyRepository = barberAvailabilyRepository;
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

    public  List<SlotTimeResponse> getTimesAvailable(Long barberId, Long serviceId, LocalDate date) {
        Services service = serviceRepository.findServiceById(serviceId).orElseThrow(() ->new ServiceNotFoundException(serviceId));
        Barber barber = barberRepository.findById(barberId).orElseThrow(() -> new BarberNotFoundException(barberId));

        String day = date.getDayOfWeek().toString();
        BarberAvailabily barberAvailabily = barberAvailabilyRepository.findByBarberIdAndDate(barber.getId(),day).orElseThrow(() -> new RuntimeException("Barber not available on this day"));
        List<Appointment> appointments = appointmentRepository.getAllOnDate(date);

        LocalTime startDay = barberAvailabily.getStartTime();
        LocalTime endDay = barberAvailabily.getEndTime();
        List<SlotTimeResponse> slotTimeResponses = new ArrayList<>();
        
        while(startDay.plus(service.getDurationMinutes(), ChronoUnit.MINUTES).isBefore(endDay) || 
              startDay.plus(service.getDurationMinutes(), ChronoUnit.MINUTES).equals(endDay)){
            LocalTime slotEnd = startDay.plus(service.getDurationMinutes(), ChronoUnit.MINUTES);
            slotTimeResponses.add(new SlotTimeResponse(startDay, slotEnd, true));
            startDay = slotEnd;
        }
        
        System.out.println("BarberAvailabily: " + barberAvailabily);
        System.out.println("Total slots: " + slotTimeResponses.size());

        return slotTimeResponses;
    }
}

