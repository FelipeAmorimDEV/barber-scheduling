package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.infra.db.models.BarberAvailabilyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BarberAvailabilyRepositoryJPA extends JpaRepository<BarberAvailabilyModel, Long> {
    List<BarberAvailabilyModel> findByBarberId(Long barberId);
}
