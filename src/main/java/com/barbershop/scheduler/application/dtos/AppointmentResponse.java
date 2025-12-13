package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Appointment;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Dados de resposta de um agendamento")
public class AppointmentResponse {
    
    @Schema(description = "ID único do agendamento", example = "1")
    private Long id;
    
    @Schema(description = "ID do barbeiro", example = "1")
    private Long barberId;
    
    @Schema(description = "ID do serviço", example = "1")
    private Long serviceId;
    
    @Schema(description = "Horário de início do agendamento", example = "2024-12-13T10:00:00")
    private LocalDateTime startTime;
    
    @Schema(description = "Horário de término do agendamento", example = "2024-12-13T10:30:00")
    private LocalDateTime endTime;
    
    @Schema(description = "Status do agendamento", example = "SCHEDULED")
    private String status;
    
    @Schema(description = "Data e hora de criação do registro", example = "2024-12-13T09:00:00")
    private LocalDateTime createdAt;

    public AppointmentResponse() {}

    public AppointmentResponse(Long id, Long barberId, Long serviceId, LocalDateTime startTime, 
                              LocalDateTime endTime, String status, LocalDateTime createdAt) {
        this.id = id;
        this.barberId = barberId;
        this.serviceId = serviceId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getBarberId() {
        return barberId;
    }
    public void setBarberId(Long barberId) {
        this.barberId = barberId;
    }

    public Long getServiceId() {
        return serviceId;
    }
    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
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

    public static AppointmentResponse fromDomain(Appointment appointment) {
        return new AppointmentResponse(
            appointment.getId(),
            appointment.getBarberId(),
            appointment.getServiceId(),
            appointment.getStartTime(),
            appointment.getEndTime(),
            appointment.getStatus(),
            appointment.getCreatedAt()
        );
    }
}

