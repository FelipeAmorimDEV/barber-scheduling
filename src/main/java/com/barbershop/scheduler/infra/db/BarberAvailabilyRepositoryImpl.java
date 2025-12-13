package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import com.barbershop.scheduler.infra.db.models.BarberAvailabilyModel;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class BarberAvailabilyRepositoryImpl implements BarberAvailabilyRepository {
    final private BarberAvailabilyRepositoryJPA barberAvailabilyRepositoryJPA;

    public BarberAvailabilyRepositoryImpl(BarberAvailabilyRepositoryJPA barberAvailabilyRepositoryJPA) {
        this.barberAvailabilyRepositoryJPA = barberAvailabilyRepositoryJPA;
    }

    @Override
    @Transactional
    public BarberAvailabily create(BarberAvailabily barberAvailabily) {
        BarberAvailabilyModel model = BarberAvailabilyModel.fromDTO(barberAvailabily);

        model = barberAvailabilyRepositoryJPA.save(model);
        return model.toDTO();
    }
}
