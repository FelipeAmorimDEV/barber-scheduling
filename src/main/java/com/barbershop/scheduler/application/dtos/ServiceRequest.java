package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Services;

public class ServiceRequest {
    private String name;
    private Double price;
    private Integer durationMinutes;

    public ServiceRequest() {}

    public ServiceRequest(String name, Double price, Integer durationMinutes) {
        this.name = name;
        this.price = price;
        this.durationMinutes = durationMinutes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }


}
