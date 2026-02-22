package com.example.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerContactInformationDTO;
import com.example.customer.service.CustomerContactInformationService;

@RestController
@RequestMapping("/customer-contact")
public class CustomerContactInformationController {

    @Autowired
    private CustomerContactInformationService service;

    // CREATE Contact
    @PostMapping
    public CustomerContactInformationDTO create(
            @RequestBody CustomerContactInformationDTO dto) {
        return service.create(dto);
    }

    // GET Contacts by Customer ID
    @GetMapping("/{customerId}")
    public List<CustomerContactInformationDTO> getByCustomer(
            @PathVariable Long customerId) {
        return service.getByCustomer(customerId);
    }

    // UPDATE Contact
    @PutMapping("/{id}")
    public CustomerContactInformationDTO update(
            @PathVariable Long id,
            @RequestBody CustomerContactInformationDTO dto) {
        return service.update(id, dto);
    }
}
