package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Services;

public class ServiceResponse {
    private Long id;
    private String name;
    private Integer durationMinutes;
    private Double price;

    public ServiceResponse(Long id, String name, Integer durationMinutes, Double price) {
        this.id = id;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.price = price;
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

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public static ServiceResponse fromDomain(Services service) {
        return new ServiceResponse(service.getId(), service.getName(), service.getDurationMinutes(), service.getPrice());
    }
}
