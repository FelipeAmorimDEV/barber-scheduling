package com.barbershop.scheduler.domain.entities;

import com.barbershop.scheduler.infra.db.models.ServiceModel;

import java.util.Objects;

public class Services {
    private Long id;
    private String name;
    private Integer durationMinutes;
    private Double price;

    public Services() {

    }

    public Services(Long id, String name, Integer durationMinutes, Double price) {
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Services service = (Services) o;
        return Objects.equals(id, service.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public static Services fromModel(ServiceModel model) {
        return new Services(model.getId(), model.getName(), model.getDurationMinutes(), model.getPrice());
    }
}
