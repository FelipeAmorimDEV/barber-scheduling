package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.application.services.ServiceUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/services")
public class ServiceResource {

    private final ServiceUseCase serviceUseCase;

    public ServiceResource(ServiceUseCase serviceUseCase) {
        this.serviceUseCase = serviceUseCase;
    }

    @PostMapping
    public ResponseEntity<ServiceResponse> createService(@RequestBody ServiceRequest dto) {
        ServiceResponse service = serviceUseCase.createService(dto);
        return ResponseEntity.ok().body(service);
    }
}
