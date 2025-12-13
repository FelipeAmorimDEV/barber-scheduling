package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.infra.db.models.BarberModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarberRepositoryJPA extends JpaRepository<BarberModel, Long> {
}
