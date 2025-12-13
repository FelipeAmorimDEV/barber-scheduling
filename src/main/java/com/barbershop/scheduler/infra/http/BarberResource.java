package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberRequest;
import com.barbershop.scheduler.application.dtos.BarberResponse;
import com.barbershop.scheduler.application.services.BarberUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/barbers")
public class BarberResource {

    private final BarberUseCase barberUseCase;

    public BarberResource(BarberUseCase barberUseCase) {
        this.barberUseCase = barberUseCase;
    }

    @PostMapping
    public ResponseEntity<BarberResponse> createBarber(@RequestBody BarberRequest dto) {
        BarberResponse barber = barberUseCase.createBarber(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(barber);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarberResponse> getBarberById(@PathVariable Long id) {
        BarberResponse barber = barberUseCase.getBarberById(id);
        return ResponseEntity.ok().body(barber);
    }

    @GetMapping
    public ResponseEntity<List<BarberResponse>> getAllBarbers() {
        List<BarberResponse> barbers = barberUseCase.getAllBarbers();
        return ResponseEntity.ok().body(barbers);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BarberResponse> updateBarber(@PathVariable Long id, @RequestBody BarberRequest dto) {
        BarberResponse barber = barberUseCase.updateBarber(id, dto);
        return ResponseEntity.ok().body(barber);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBarber(@PathVariable Long id) {
        barberUseCase.deleteBarber(id);
        return ResponseEntity.noContent().build();
    }

}
