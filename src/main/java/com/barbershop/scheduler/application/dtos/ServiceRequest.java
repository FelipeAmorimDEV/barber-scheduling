package com.barbershop.scheduler.application.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados para criação ou atualização de um serviço")
public class ServiceRequest {
    
    @Schema(description = "Nome do serviço", example = "Corte de Cabelo")
    private String name;
    
    @Schema(description = "Preço do serviço", example = "50.00")
    private Double price;
    
    @Schema(description = "Duração do serviço em minutos", example = "30")
    private Integer durationMinutes;

    public ServiceRequest() {}

    public ServiceRequest(String name, Double price, Integer durationMinutes) {
        this.name = name;
        this.price = price;
        this.durationMinutes = durationMinutes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }


}
