package com.example.customer.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerProofOfIdDTO;
import com.example.customer.service.CustomerProofOfIdService;

@RestController
@RequestMapping("/customer-proof")
public class CustomerProofOfIdController {

    @Autowired
    private CustomerProofOfIdService service;

    @PostMapping
    public CustomerProofOfIdDTO create(
            @RequestBody CustomerProofOfIdDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{customerId}")
    public List<CustomerProofOfIdDTO> getByCustomer(
            @PathVariable Long customerId) {
        return service.getByCustomer(customerId);
    }

    @PutMapping("/{id}")
    public CustomerProofOfIdDTO update(
            @PathVariable Long id,
            @RequestBody CustomerProofOfIdDTO dto) {
        return service.update(id, dto);
    }
}
