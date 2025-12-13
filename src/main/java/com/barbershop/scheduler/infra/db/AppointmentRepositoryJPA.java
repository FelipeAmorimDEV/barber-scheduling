package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.infra.db.models.AppointmentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepositoryJPA extends JpaRepository<AppointmentModel, Long> {
}

