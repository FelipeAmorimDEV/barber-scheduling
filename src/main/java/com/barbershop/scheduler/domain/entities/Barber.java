package com.barbershop.scheduler.domain.entities;

import java.time.LocalDateTime;

public class Barber {
    private Long id;
    private String name;
    private Boolean active;
    private LocalDateTime createdAt;

    public Barber() {

    }

    public Barber(Long id,String name, Boolean active, LocalDateTime createdAt) {
        this.name = name;
        this.active = active;
        this.createdAt = createdAt;
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
