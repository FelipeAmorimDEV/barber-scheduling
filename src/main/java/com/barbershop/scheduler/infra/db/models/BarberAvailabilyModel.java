package com.barbershop.scheduler.infra.db.models;

import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_barber_availability")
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

    @ManyToOne
    @JoinColumn(name = "barber_id", nullable = false)
    private BarberModel barber;

    public BarberAvailabilyModel() {}

    public BarberAvailabilyModel(Long id, String dayOfWeek, LocalDateTime startTime, LocalDateTime endTime, BarberModel barber) {
        this.id = id;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.barber = barber;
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
    
    public BarberModel getBarber() {
        return barber;
    }
    public void setBarber(BarberModel barber) {
        this.barber = barber;
    }

    public static BarberAvailabilyModel fromDomain(BarberAvailabily barberAvailabily, BarberModel barber) {
        return new BarberAvailabilyModel(
            barberAvailabily.getId(), 
            barberAvailabily.getDayOfWeek(), 
            barberAvailabily.getStartTime(), 
            barberAvailabily.getEndTime(),
            barber
        );
    }

    public BarberAvailabily toDomain() {
        return new BarberAvailabily(
            this.id,
            this.barber.getId(), 
            this.dayOfWeek, 
            this.startTime, 
            this.endTime
        );
    }

}
