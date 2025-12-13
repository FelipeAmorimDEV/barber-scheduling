package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.BarberRequest;
import com.barbershop.scheduler.application.dtos.BarberResponse;
import com.barbershop.scheduler.application.services.BarberUseCase;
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
@RequestMapping(path = "/barbers")
@Tag(name = "Barbers", description = "Endpoints para gerenciamento de barbeiros")
public class BarberResource {

    private final BarberUseCase barberUseCase;

    public BarberResource(BarberUseCase barberUseCase) {
        this.barberUseCase = barberUseCase;
    }

    @PostMapping
    @Operation(summary = "Criar novo barbeiro", description = "Cria um novo barbeiro no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Barbeiro criado com sucesso",
                content = @Content(schema = @Schema(implementation = BarberResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberResponse> createBarber(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do barbeiro a ser criado",
                    required = true,
                    content = @Content(schema = @Schema(implementation = BarberRequest.class))
            )
            @RequestBody BarberRequest dto) {
        BarberResponse barber = barberUseCase.createBarber(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(barber);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar barbeiro por ID", description = "Retorna os dados de um barbeiro específico pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Barbeiro encontrado com sucesso",
                content = @Content(schema = @Schema(implementation = BarberResponse.class))),
        @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberResponse> getBarberById(
            @Parameter(description = "ID do barbeiro", required = true, example = "1")
            @PathVariable Long id) {
        BarberResponse barber = barberUseCase.getBarberById(id);
        return ResponseEntity.ok().body(barber);
    }

    @GetMapping
    @Operation(summary = "Listar todos os barbeiros", description = "Retorna uma lista com todos os barbeiros cadastrados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<BarberResponse>> getAllBarbers() {
        List<BarberResponse> barbers = barberUseCase.getAllBarbers();
        return ResponseEntity.ok().body(barbers);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar barbeiro", description = "Atualiza os dados de um barbeiro existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Barbeiro atualizado com sucesso",
                content = @Content(schema = @Schema(implementation = BarberResponse.class))),
        @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<BarberResponse> updateBarber(
            @Parameter(description = "ID do barbeiro", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do barbeiro",
                    required = true,
                    content = @Content(schema = @Schema(implementation = BarberRequest.class))
            )
            @RequestBody BarberRequest dto) {
        BarberResponse barber = barberUseCase.updateBarber(id, dto);
        return ResponseEntity.ok().body(barber);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar barbeiro", description = "Remove um barbeiro do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Barbeiro deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> deleteBarber(
            @Parameter(description = "ID do barbeiro", required = true, example = "1")
            @PathVariable Long id) {
        barberUseCase.deleteBarber(id);
        return ResponseEntity.noContent().build();
    }

}
