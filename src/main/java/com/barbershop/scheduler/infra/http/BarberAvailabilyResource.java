package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberAvailabilyRequest;
import com.barbershop.scheduler.application.dtos.BarberAvailabilyResponse;
import com.barbershop.scheduler.application.services.BarberAvailabilyUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
                content = @Content(schema = @Schema(implementation = BarberAvailabilyResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberAvailabilyResponse> createBarberAvailabily(@RequestBody BarberAvailabilyRequest dto) {
        BarberAvailabilyResponse response = barberAvailabilyUseCase.createBarberAvailabily(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar disponibilidade por ID", 
               description = "Retorna os dados de uma disponibilidade específica pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Disponibilidade encontrada com sucesso",
                content = @Content(schema = @Schema(implementation = BarberAvailabilyResponse.class))),
        @ApiResponse(responseCode = "404", description = "Disponibilidade não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberAvailabilyResponse> getById(
            @Parameter(description = "ID da disponibilidade", required = true, example = "1")
            @PathVariable Long id) {
        BarberAvailabilyResponse response = barberAvailabilyUseCase.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Listar todas as disponibilidades", 
               description = "Retorna uma lista com todas as disponibilidades cadastradas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<BarberAvailabilyResponse>> getAll() {
        List<BarberAvailabilyResponse> responses = barberAvailabilyUseCase.getAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/barber/{barberId}")
    @Operation(summary = "Listar disponibilidades por barbeiro", 
               description = "Retorna todas as disponibilidades de um barbeiro específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<BarberAvailabilyResponse>> getByBarberId(
            @Parameter(description = "ID do barbeiro", required = true, example = "1")
            @PathVariable Long barberId) {
        List<BarberAvailabilyResponse> responses = barberAvailabilyUseCase.getByBarberId(barberId);
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar disponibilidade", 
               description = "Atualiza os dados de uma disponibilidade existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Disponibilidade atualizada com sucesso",
                content = @Content(schema = @Schema(implementation = BarberAvailabilyResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Disponibilidade não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberAvailabilyResponse> update(
            @Parameter(description = "ID da disponibilidade", required = true, example = "1")
            @PathVariable Long id,
            @RequestBody BarberAvailabilyRequest dto) {
        BarberAvailabilyResponse response = barberAvailabilyUseCase.update(id, dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar disponibilidade", 
               description = "Remove uma disponibilidade do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Disponibilidade deletada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Disponibilidade não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID da disponibilidade", required = true, example = "1")
            @PathVariable Long id) {
        barberAvailabilyUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
