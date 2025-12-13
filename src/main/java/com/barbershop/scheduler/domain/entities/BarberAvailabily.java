package com.barbershop.scheduler.domain.entities;

import java.time.LocalDateTime;

public class BarberAvailabily {
    private Long id;
    private String dayOfWeek;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long barberId;

    public BarberAvailabily() {

    }

    public BarberAvailabily(Long id,Long barberId, String dayOfWeek, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.barberId = barberId;

    }



    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public Long getBarberId() {
        return barberId;
    }
    public void setBarberId(Long barberId) {
        this.barberId = barberId;
    }
}
