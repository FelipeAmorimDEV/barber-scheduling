package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Dados para criação de disponibilidade de um barbeiro")
public class BarberAvailabilyRequest {
    
    @Schema(description = "Dia da semana", example = "MONDAY")
    private String dayOfWeek;
    
    @Schema(description = "Horário de início da disponibilidade", example = "2024-12-13T08:00:00")
    private LocalDateTime startTime;
    
    @Schema(description = "Horário de término da disponibilidade", example = "2024-12-13T18:00:00")
    private LocalDateTime endTime;

    public BarberAvailabilyRequest() {

    }

    public BarberAvailabilyRequest(String dayOfWeek, LocalDateTime startTime, LocalDateTime endTime) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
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
}
