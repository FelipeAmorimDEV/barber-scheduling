package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Dados para criação de um agendamento")
public class AppointmentRequest {
    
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

    public AppointmentRequest() {}

    public AppointmentRequest(Long barberId, Long serviceId, LocalDateTime startTime, LocalDateTime endTime, String status) {
        this.barberId = barberId;
        this.serviceId = serviceId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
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
}

