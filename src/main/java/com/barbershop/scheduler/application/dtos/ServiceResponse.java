package com.barbershop.scheduler.application.dtos;

import com.barbershop.scheduler.domain.entities.Services;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados de resposta de um serviço")
public class ServiceResponse {
    
    @Schema(description = "ID único do serviço", example = "1")
    private Long id;
    
    @Schema(description = "Nome do serviço", example = "Corte de Cabelo")
    private String name;
    
    @Schema(description = "Duração do serviço em minutos", example = "30")
    private Integer durationMinutes;
    
    @Schema(description = "Preço do serviço", example = "50.00")
    private Double price;

    public ServiceResponse(Long id, String name, Integer durationMinutes, Double price) {
        this.id = id;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public static ServiceResponse fromDomain(Services service) {
        return new ServiceResponse(service.getId(), service.getName(), service.getDurationMinutes(), service.getPrice());
    }
}
