package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberRequest;
import com.barbershop.scheduler.application.dtos.BarberResponse;
import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.application.services.BarberUseCase;
import com.barbershop.scheduler.application.services.ServiceUseCase;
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

}
