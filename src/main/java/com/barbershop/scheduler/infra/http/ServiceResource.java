package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.application.services.ServiceUseCase;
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
@RequestMapping(path = "/services")
@Tag(name = "Services", description = "Endpoints para gerenciamento de serviços")
public class ServiceResource {

    private final ServiceUseCase serviceUseCase;

    public ServiceResource(ServiceUseCase serviceUseCase) {
        this.serviceUseCase = serviceUseCase;
    }

    @PostMapping
    @Operation(summary = "Criar novo serviço", description = "Cria um novo serviço no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Serviço criado com sucesso",
                content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ServiceResponse> createService(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do serviço a ser criado",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceRequest.class))
            )
            @RequestBody ServiceRequest dto) {
        ServiceResponse service = serviceUseCase.createService(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(service);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar serviço por ID", description = "Retorna os dados de um serviço específico pelo seu ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serviço encontrado com sucesso",
                content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
        @ApiResponse(responseCode = "404", description = "Serviço não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ServiceResponse> getServiceById(
            @Parameter(description = "ID do serviço", required = true, example = "1")
            @PathVariable Long id) {
        ServiceResponse service = serviceUseCase.getServiceById(id);
        return ResponseEntity.ok().body(service);
    }

    @GetMapping
    @Operation(summary = "Listar todos os serviços", description = "Retorna uma lista com todos os serviços cadastrados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<ServiceResponse>> getAllServices() {
        List<ServiceResponse> services = serviceUseCase.getAllServices();
        return ResponseEntity.ok().body(services);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar serviço", description = "Atualiza os dados de um serviço existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Serviço atualizado com sucesso",
                content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
        @ApiResponse(responseCode = "404", description = "Serviço não encontrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ServiceResponse> updateService(
            @Parameter(description = "ID do serviço", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do serviço",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceRequest.class))
            )
            @RequestBody ServiceRequest dto) {
        ServiceResponse service = serviceUseCase.updateService(id, dto);
        return ResponseEntity.ok().body(service);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar serviço", description = "Remove um serviço do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Serviço deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Serviço não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> deleteService(
            @Parameter(description = "ID do serviço", required = true, example = "1")
            @PathVariable Long id) {
        serviceUseCase.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
