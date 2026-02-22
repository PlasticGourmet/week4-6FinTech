package com.example.customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerAddressDTO;
import com.example.customer.service.CustomerAddressService;


@RestController
@RequestMapping("/customer-address")
public class CustomerAddressController {

    @Autowired
    private CustomerAddressService service;

    // ================= CREATE =================
    @PostMapping
    public CustomerAddressDTO create(
            @RequestBody CustomerAddressDTO dto) {
        return service.create(dto);
    }

    // ================= GET BY CUSTOMER =================
    @GetMapping("/{customerId}")
    public List<CustomerAddressDTO> getByCustomer(
            @PathVariable Long customerId) {
        return service.getByCustomer(customerId);
    }

    // ================= UPDATE =================
    @PutMapping("/{id}")
    public CustomerAddressDTO update(
            @PathVariable Long id,
            @RequestBody CustomerAddressDTO dto) {
        return service.update(id, dto);
    }
}
