package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.AppointmentRequest;
import com.barbershop.scheduler.application.dtos.AppointmentResponse;
import com.barbershop.scheduler.application.services.AppointmentUseCase;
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
@RequestMapping("/appointments")
@Tag(name = "Appointments", description = "Endpoints para gerenciamento de agendamentos")
public class AppointmentResource {

    private final AppointmentUseCase appointmentUseCase;

    public AppointmentResource(AppointmentUseCase appointmentUseCase) {
        this.appointmentUseCase = appointmentUseCase;
    }

    @PostMapping
    @Operation(summary = "Criar agendamento", 
               description = "Cria um novo agendamento no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Agendamento criado com sucesso",
                content = @Content(schema = @Schema(implementation = AppointmentResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Barbeiro ou serviço não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AppointmentResponse> createAppointment(@RequestBody AppointmentRequest dto) {
        AppointmentResponse response = appointmentUseCase.createAppointment(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

