package com.barbershop.scheduler.infra.db.models;

import com.barbershop.scheduler.domain.entities.Appointment;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_appointments")
public class AppointmentModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "barber_id", nullable = false)
    private BarberModel barber;
    
    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private ServiceModel service;
    
    @Column(nullable = false)
    private LocalDateTime startTime;
    
    @Column(nullable = false)
    private LocalDateTime endTime;
    
    @Column(nullable = false)
    private String status;
    
    private LocalDateTime createdAt;

    public AppointmentModel() {}

    public AppointmentModel(Long id, BarberModel barber, ServiceModel service, 
                           LocalDateTime startTime, LocalDateTime endTime, 
                           String status, LocalDateTime createdAt) {
        this.id = id;
        this.barber = barber;
        this.service = service;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public BarberModel getBarber() {
        return barber;
    }
    public void setBarber(BarberModel barber) {
        this.barber = barber;
    }

    public ServiceModel getService() {
        return service;
    }
    public void setService(ServiceModel service) {
        this.service = service;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static AppointmentModel fromDomain(Appointment appointment, BarberModel barber, ServiceModel service) {
        return new AppointmentModel(
            appointment.getId(),
            barber,
            service,
            appointment.getStartTime(),
            appointment.getEndTime(),
            appointment.getStatus(),
            appointment.getCreatedAt()
        );
    }

    public Appointment toDomain() {
        return new Appointment(
            this.id,
            this.barber.getId(),
            this.service.getId(),
            this.startTime,
            this.endTime,
            this.status,
            this.createdAt
        );
    }
}

