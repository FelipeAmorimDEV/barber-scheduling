package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalTime;

@Schema(description = "Dados para criação de disponibilidade de um barbeiro")
public class BarberAvailabilyRequest {
    
    @Schema(description = "Dia da semana", example = "MONDAY")
    private String dayOfWeek;
    
    @Schema(description = "Horário de início da disponibilidade", example = "08:00:00")
    private LocalTime startTime;
    
    @Schema(description = "Horário de término da disponibilidade", example = "18:00:00")
    private LocalTime endTime;

    @Schema(description = "Id do barbeiro", example = "1")
    private Long barberId;

    public BarberAvailabilyRequest() {

    }

    public BarberAvailabilyRequest(Long barberId, String dayOfWeek, LocalTime startTime, LocalTime endTime) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.barberId = barberId;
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
    public LocalTime getStartTime() {
        return startTime;
    }
    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }
    public LocalTime getEndTime() {
        return endTime;
    }
    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
