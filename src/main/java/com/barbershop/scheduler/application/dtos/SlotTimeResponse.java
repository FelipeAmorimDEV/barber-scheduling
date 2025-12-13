package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Schema(description = "Horário disponível para agendamento")
public class SlotTimeResponse {
    
    @Schema(description = "Horário de início do slot", example = "2024-12-13T10:00:00")
    private LocalTime startTime;
    
    @Schema(description = "Horário de término do slot", example = "2024-12-13T10:30:00")
    private LocalTime endTime;
    
    @Schema(description = "Se o horário está disponível", example = "true")
    private Boolean available;

    public SlotTimeResponse() {}

    public SlotTimeResponse(LocalTime startTime, LocalTime endTime, Boolean available) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = available;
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

    public Boolean getAvailable() {
        return available;
    }
    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
