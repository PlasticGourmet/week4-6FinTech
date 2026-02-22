package com.example.customer.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.customer.dto.CustomerClassificationTypeDTO;
import com.example.customer.service.CustomerClassificationTypeService;

@RestController
@RequestMapping("/classification")
public class CustomerClassificationTypeController {

    @Autowired
    private CustomerClassificationTypeService service;

    @PostMapping
    public CustomerClassificationTypeDTO create(
            @RequestBody CustomerClassificationTypeDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<CustomerClassificationTypeDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public CustomerClassificationTypeDTO update(
            @PathVariable Long id,
            @RequestBody CustomerClassificationTypeDTO dto) {
        return service.update(id, dto);
    }
}
