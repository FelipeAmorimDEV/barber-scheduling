package com.barbershop.scheduler.infra.db.models;

import com.barbershop.scheduler.domain.entities.Services;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_service")
public class ServiceModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(updatable = false)
    private String name;
    @Column(nullable = false)
    private Integer durationMinutes;
    @Column(nullable = false)
    private Double price;

    public ServiceModel() {}

    public ServiceModel(Long id, String name, int durationMinutes, Double price) {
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public static ServiceModel fromDomain(Services service) {
        return new ServiceModel(service.getId(), service.getName(), service.getDurationMinutes(), service.getPrice());
    }
}
