package com.barbershop.scheduler.infra.http;

import com.barbershop.scheduler.application.dtos.ServiceRequest;
import com.barbershop.scheduler.application.dtos.ServiceResponse;
import com.barbershop.scheduler.application.services.ServiceUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        return ResponseEntity.status(HttpStatus.CREATED).body(service);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse> getServiceById(@PathVariable Long id) {
        ServiceResponse service = serviceUseCase.getServiceById(id);
        return ResponseEntity.ok().body(service);
    }

    @GetMapping
    public ResponseEntity<List<ServiceResponse>> getAllServices() {
        List<ServiceResponse> services = serviceUseCase.getAllServices();
        return ResponseEntity.ok().body(services);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceResponse> updateService(@PathVariable Long id, @RequestBody ServiceRequest dto) {
        ServiceResponse service = serviceUseCase.updateService(id, dto);
        return ResponseEntity.ok().body(service);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        serviceUseCase.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
