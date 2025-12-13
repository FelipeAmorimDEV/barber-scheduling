package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Barber;

import java.time.LocalDateTime;

public class BarberResponse {
    private Long id;
    private String name;
    private Boolean active;
    private LocalDateTime createdAt;

    public BarberResponse() {}

    public BarberResponse(Long id, String name, Boolean active, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {}

    public String getName() {
        return name;
    }
    public void setName(String name) {}

    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {}

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static BarberResponse fromDomain(Barber barber) {
        return new BarberResponse(barber.getId(), barber.getName(), barber.getActive(), barber.getCreatedAt());
    }


}
