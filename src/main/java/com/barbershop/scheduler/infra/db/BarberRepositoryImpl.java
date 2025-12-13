package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.Barber;
import com.barbershop.scheduler.domain.repositories.BarberRepository;
import com.barbershop.scheduler.infra.db.models.BarberModel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Override
    public Optional<Barber> findById(Long id) {
        return barberRepositoryJPA.findById(id)
                .map(BarberModel::toDomain);
    }

    @Override
    public List<Barber> findAll() {
        return barberRepositoryJPA.findAll()
                .stream()
                .map(BarberModel::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Barber update(Barber barber) {
        BarberModel model = BarberModel.fromDTO(barber);
        model = barberRepositoryJPA.save(model);

        return model.toDomain();
    }

    @Override
    public void deleteById(Long id) {
        barberRepositoryJPA.deleteById(id);
    }
}
