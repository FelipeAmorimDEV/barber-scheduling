package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.application.services.BarberAvailabilyUseCase;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/barber-availability")
public class BarberAvailabilyResource {

    private final BarberAvailabilyUseCase barberAvailabilyUseCase;
    public BarberAvailabilyResource(BarberAvailabilyUseCase barberAvailabilyUseCase) {
        this.barberAvailabilyUseCase = barberAvailabilyUseCase;
    }

    @PostMapping
    public String createBarberAvailabily(@RequestBody BarberAvailabilyRequest dto) {
        barberAvailabilyUseCase.createBarberAvailabily(dto);
        return "Barber availabily created successfully!";
    }
}
