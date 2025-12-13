package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Dados de resposta de disponibilidade de um barbeiro")
public class BarberAvailabilyResponse {
    
    @Schema(description = "ID único da disponibilidade", example = "1")
    private Long id;
    
    @Schema(description = "ID do barbeiro", example = "1")
    private Long barberId;
    
    @Schema(description = "Dia da semana", example = "MONDAY")
    private String dayOfWeek;
    
    @Schema(description = "Horário de início da disponibilidade", example = "2024-12-13T08:00:00")
    private LocalDateTime startTime;
    
    @Schema(description = "Horário de término da disponibilidade", example = "2024-12-13T18:00:00")
    private LocalDateTime endTime;

    public BarberAvailabilyResponse() {}

    public BarberAvailabilyResponse(Long id, Long barberId, String dayOfWeek, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.barberId = barberId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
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

    public String getDayOfWeek() {
        return dayOfWeek;
    }
    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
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

    public static BarberAvailabilyResponse fromDomain(BarberAvailabily barberAvailabily) {
        return new BarberAvailabilyResponse(
            barberAvailabily.getId(),
            barberAvailabily.getBarberId(),
            barberAvailabily.getDayOfWeek(),
            barberAvailabily.getStartTime(),
            barberAvailabily.getEndTime()
        );
    }
}

