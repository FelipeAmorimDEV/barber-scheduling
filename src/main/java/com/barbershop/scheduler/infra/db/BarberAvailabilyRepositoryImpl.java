package com.barbershop.scheduler.infra.db;

import com.barbershop.scheduler.domain.entities.BarberAvailabily;
import com.barbershop.scheduler.domain.exceptions.BarberNotFoundException;
import com.barbershop.scheduler.domain.repositories.BarberAvailabilyRepository;
import com.barbershop.scheduler.infra.db.models.BarberAvailabilyModel;
import com.barbershop.scheduler.infra.db.models.BarberModel;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class BarberAvailabilyRepositoryImpl implements BarberAvailabilyRepository {
    
    private final BarberAvailabilyRepositoryJPA barberAvailabilyRepositoryJPA;
    private final BarberRepositoryJPA barberRepositoryJPA;

    public BarberAvailabilyRepositoryImpl(
            BarberAvailabilyRepositoryJPA barberAvailabilyRepositoryJPA,
            BarberRepositoryJPA barberRepositoryJPA) {
        this.barberAvailabilyRepositoryJPA = barberAvailabilyRepositoryJPA;
        this.barberRepositoryJPA = barberRepositoryJPA;
    }

    @Override
    @Transactional
    public BarberAvailabily create(BarberAvailabily barberAvailabily) {
        // Buscar o BarberModel pelo ID
        BarberModel barberModel = barberRepositoryJPA.findById(barberAvailabily.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(barberAvailabily.getBarberId()));
        
        // Converter para Model passando o BarberModel
        BarberAvailabilyModel model = BarberAvailabilyModel.fromDomain(barberAvailabily, barberModel);
        
        // Salvar e retornar
        model = barberAvailabilyRepositoryJPA.save(model);
        return model.toDomain();
    }

    @Override
    public Optional<BarberAvailabily> findById(Long id) {
        return barberAvailabilyRepositoryJPA.findById(id)
                .map(BarberAvailabilyModel::toDomain);
    }

    @Override
    public Optional<BarberAvailabily> findByBarberIdAndDate(Long id, String date) {
        return barberAvailabilyRepositoryJPA.findByBarberIdAndDate(id, date)
                .map(BarberAvailabilyModel::toDomain);
    }

    @Override
    public List<BarberAvailabily> findAll() {
        return barberAvailabilyRepositoryJPA.findAll()
                .stream()
                .map(BarberAvailabilyModel::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<BarberAvailabily> findByBarberId(Long barberId) {
        return barberAvailabilyRepositoryJPA.findByBarberId(barberId)
                .stream()
                .map(BarberAvailabilyModel::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BarberAvailabily update(BarberAvailabily barberAvailabily) {
        // Buscar o BarberModel pelo ID
        BarberModel barberModel = barberRepositoryJPA.findById(barberAvailabily.getBarberId())
                .orElseThrow(() -> new BarberNotFoundException(barberAvailabily.getBarberId()));
        
        // Converter para Model passando o BarberModel
        BarberAvailabilyModel model = BarberAvailabilyModel.fromDomain(barberAvailabily, barberModel);
        
        // Salvar e retornar
        model = barberAvailabilyRepositoryJPA.save(model);
        return model.toDomain();
    }

    @Override
    public void deleteById(Long id) {
        barberAvailabilyRepositoryJPA.deleteById(id);
    }
}
