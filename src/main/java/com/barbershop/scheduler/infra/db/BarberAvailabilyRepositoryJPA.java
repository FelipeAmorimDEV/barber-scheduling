package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.infra.db.models.BarberAvailabilyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BarberAvailabilyRepositoryJPA extends JpaRepository<BarberAvailabilyModel, Long> {
    List<BarberAvailabilyModel> findByBarberId(Long barberId);

    @Query(value = "SELECT * FROM tb_barber_availability WHERE barber_id=:barberId AND day_of_week=:date", nativeQuery = true)
    Optional<BarberAvailabilyModel> findByBarberIdAndDate(@Param("barberId") Long barberId, @Param("date") String date);
}
