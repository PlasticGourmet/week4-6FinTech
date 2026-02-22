package com.example.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerNameDTO;
import com.example.customer.service.CustomerNameService;

@RestController
@RequestMapping("/customer-name")
public class CustomerNameController {

    @Autowired
    private CustomerNameService service;

    // CREATE Customer Name
    @PostMapping
    public CustomerNameDTO create(
            @RequestBody CustomerNameDTO dto) {
        return service.create(dto);
    }

    // GET Names by Customer ID
    @GetMapping("/{customerId}")
    public List<CustomerNameDTO> getByCustomer(
            @PathVariable Long customerId) {
        return service.getByCustomer(customerId);
    }

    // UPDATE Customer Name
    @PutMapping("/{id}")
    public CustomerNameDTO update(
            @PathVariable Long id,
            @RequestBody CustomerNameDTO dto) {
        return service.update(id, dto);
    }
}
