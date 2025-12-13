package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.infra.db.models.ServiceModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceRepositoryJPA extends JpaRepository<ServiceModel, Long> {

}
