package com.example.customer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer.dto.CustomerDetailDTO;
import com.example.customer.service.CustomerDetailService;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/fintech/customers")
public class CustomerDetailController {
	
	private final CustomerDetailService service;  
	
	public CustomerDetailController(CustomerDetailService service) {
		this.service=service;
	}
	
	@PostMapping
	public ResponseEntity<CustomerDetailDTO> create(@Valid @RequestBody CustomerDetailDTO dto ){
		CustomerDetailDTO created = service.createCustomer(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}
	@GetMapping("/{id}")
    public ResponseEntity<CustomerDetailDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCustomerById(id));
    }
	@GetMapping
    public ResponseEntity<List<CustomerDetailDTO>> getAll() {
        return ResponseEntity.ok(service.getAllCustomers());
    }
	 @PutMapping("/{id}")
	    public ResponseEntity<CustomerDetailDTO> update(@PathVariable Long id, @Valid @RequestBody CustomerDetailDTO dto) {
	        return ResponseEntity.ok(service.updateCustomer(id, dto));
	    }
	 @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        service.deleteCustomer(id);
	        return ResponseEntity.noContent().build();
	    }
	 

}
