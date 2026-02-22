package com.example.customer.controller;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerIdentificationDTO;
import com.example.customer.service.CustomerIdentificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/fintech/customers/{customerId}/identification")
public class CustomerIdentificationController {

    private final CustomerIdentificationService service;

    public CustomerIdentificationController(CustomerIdentificationService service) {
        this.service = service;
    }

    // =========================
    // CREATE
    // =========================
    @PostMapping
    public ResponseEntity<CustomerIdentificationDTO> create(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerIdentificationDTO dto) {

        CustomerIdentificationDTO created =
                service.addIdentification(customerId, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // =========================
    // READ
    // =========================
    @GetMapping
    public ResponseEntity<CustomerIdentificationDTO> getByCustomerId(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                service.getIdentificationByCustomerId(customerId));
    }

    // =========================
    // UPDATE
    // =========================
    @PutMapping
    public ResponseEntity<CustomerIdentificationDTO> update(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerIdentificationDTO dto) {

        return ResponseEntity.ok(
                service.updateIdentification(customerId, dto));
    }

    // =========================
    // DELETE
    // =========================
    @DeleteMapping
    public ResponseEntity<Void> delete(
            @PathVariable Long customerId) {

        service.deleteIdentification(customerId);
        return ResponseEntity.noContent().build();
    }
}
