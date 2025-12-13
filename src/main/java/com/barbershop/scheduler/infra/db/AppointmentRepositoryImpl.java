package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.Appointment;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.exceptions.ServiceNotFoundException;
import com.barbershop.scheduler.domain.repositories.AppointmentRepository;
import com.barbershop.scheduler.infra.db.models.AppointmentModel;
import com.barbershop.scheduler.infra.db.models.BarberModel;
import com.barbershop.scheduler.infra.db.models.ServiceModel;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class AppointmentRepositoryImpl implements AppointmentRepository {
    
    private final AppointmentRepositoryJPA appointmentRepositoryJPA;
    private final BarberRepositoryJPA barberRepositoryJPA;
    private final ServiceRepositoryJPA serviceRepositoryJPA;

    public AppointmentRepositoryImpl(
            AppointmentRepositoryJPA appointmentRepositoryJPA,
            BarberRepositoryJPA barberRepositoryJPA,
            ServiceRepositoryJPA serviceRepositoryJPA) {
        this.appointmentRepositoryJPA = appointmentRepositoryJPA;
        this.barberRepositoryJPA = barberRepositoryJPA;
        this.serviceRepositoryJPA = serviceRepositoryJPA;
    }

    @Override
    @Transactional
    public Appointment create(Appointment appointment) {
        // Buscar o BarberModel pelo ID
        BarberModel barberModel = barberRepositoryJPA.findById(appointment.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(appointment.getBarberId()));
        
        // Buscar o ServiceModel pelo ID
        ServiceModel serviceModel = serviceRepositoryJPA.findById(appointment.getServiceId())
                .orElseThrow(() -> new ServiceNotFoundException(appointment.getServiceId()));
        
        // Converter para Model passando os modelos
        AppointmentModel model = AppointmentModel.fromDomain(appointment, barberModel, serviceModel);
        
        // Salvar e retornar
        model = appointmentRepositoryJPA.save(model);
        return model.toDomain();
    }

    @Override
    public List<Appointment> getAllOnDate(LocalDate date) {
        return List.of();
    }
}

