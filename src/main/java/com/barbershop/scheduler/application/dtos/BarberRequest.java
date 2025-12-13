package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação ou atualização de um barbeiro")
public class BarberRequest {
    
    @Schema(description = "Nome do barbeiro", example = "João Silva")
    private String name;
    
    @Schema(description = "Status de atividade do barbeiro", example = "true")
    private Boolean active;

    public BarberRequest() {}

    public BarberRequest(String name, Boolean active) {
        this.name = name;
        this.active = active;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }
}
