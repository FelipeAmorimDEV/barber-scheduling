package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.application.services.BarberAvailabilyUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/barber-availability")
@Tag(name = "Barber Availability", description = "Endpoints para gerenciamento de disponibilidade de barbeiros")
public class BarberAvailabilyResource {

    private final BarberAvailabilyUseCase barberAvailabilyUseCase;
    
    public BarberAvailabilyResource(BarberAvailabilyUseCase barberAvailabilyUseCase) {
        this.barberAvailabilyUseCase = barberAvailabilyUseCase;
    }

    @PostMapping
    @Operation(summary = "Criar disponibilidade de barbeiro", 
               description = "Registra a disponibilidade de horário de um barbeiro para um dia da semana")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Disponibilidade criada com sucesso",
                content = @Content(schema = @Schema(implementation = String.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<String> createBarberAvailabily(@RequestBody BarberAvailabilyRequest dto) {
        barberAvailabilyUseCase.createBarberAvailabily(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Barber availability created successfully!");
    }
}
