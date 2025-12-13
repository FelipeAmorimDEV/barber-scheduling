package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import com.barbershop.scheduler.infra.db.models.BarberModel;
import org.springframework.stereotype.Repository;

@Repository
public class BarberRepositoryImpl implements BarberRepository {

    private final BarberRepositoryJPA barberRepositoryJPA;

    public BarberRepositoryImpl(BarberRepositoryJPA barberRepositoryJPA) {
        this.barberRepositoryJPA = barberRepositoryJPA;
    }

    @Override
    public Barber create(Barber barber) {
        BarberModel model = BarberModel.fromDTO(barber);
        model = barberRepositoryJPA.save(model);

        return model.toDomain();
    }
}
