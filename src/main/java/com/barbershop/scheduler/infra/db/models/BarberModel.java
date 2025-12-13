package com.barbershop.scheduler.infra.db.models;

import com.barbershop.scheduler.domain.entities.Barber;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_barber")
public class BarberModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private Boolean active;
    private LocalDateTime createdAt;

    public BarberModel() {}

    public BarberModel(Long id, String name, Boolean active, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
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

    public static BarberModel fromDTO(Barber barber) {
        return new BarberModel(barber.getId(), barber.getName(), barber.getActive(), barber.getCreatedAt());
    }

    public Barber toDomain() {
        return new Barber(id, name, active, createdAt);
    }

}
