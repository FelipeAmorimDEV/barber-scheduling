package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Barber;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Dados de resposta de um barbeiro")
public class BarberResponse {
    
    @Schema(description = "ID único do barbeiro", example = "1")
    private Long id;
    
    @Schema(description = "Nome do barbeiro", example = "João Silva")
    private String name;
    
    @Schema(description = "Status de atividade do barbeiro", example = "true")
    private Boolean active;
    
    @Schema(description = "Data e hora de criação do registro", example = "2024-12-13T10:30:00")
    private LocalDateTime createdAt;

    public BarberResponse() {}

    public BarberResponse(Long id, String name, Boolean active, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.active = active;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {}

    public String getName() {
        return name;
    }
    public void setName(String name) {}

    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {}

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static BarberResponse fromDomain(Barber barber) {
        return new BarberResponse(barber.getId(), barber.getName(), barber.getActive(), barber.getCreatedAt());
    }


}
