package com.barbershop.scheduler.infra.db.models;

import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class BarberAvailabilyModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String dayOfWeek;
    @Column(nullable = false)
    private LocalDateTime startTime;
    @Column(nullable = false)
    private LocalDateTime endTime;

    public BarberAvailabilyModel() {}

    public BarberAvailabilyModel(Long id,String dayOfWeek, LocalDateTime startTime, LocalDateTime endTime) {
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.id = id;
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

    public static BarberAvailabilyModel fromDTO(BarberAvailabily barberAvailabily) {
        return new BarberAvailabilyModel(barberAvailabily.getId(), barberAvailabily.getDayOfWeek(), barberAvailabily.getStartTime(), barberAvailabily.getEndTime());
    }

    public BarberAvailabily toDTO() {
        return new BarberAvailabily(this.id, this.dayOfWeek, this.startTime, this.endTime);
    }

}
