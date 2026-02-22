package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerProofOfIdDTO;

public interface CustomerProofOfIdService {

    CustomerProofOfIdDTO create(CustomerProofOfIdDTO dto);

    List<CustomerProofOfIdDTO> getByCustomer(Long customerId);

    CustomerProofOfIdDTO update(Long id, CustomerProofOfIdDTO dto);
}
