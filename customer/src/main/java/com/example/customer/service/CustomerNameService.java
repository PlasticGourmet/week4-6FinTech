package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerNameDTO;

public interface CustomerNameService {

    CustomerNameDTO create(CustomerNameDTO dto);

    List<CustomerNameDTO> getByCustomer(Long customerId);

    CustomerNameDTO update(Long id, CustomerNameDTO dto);
}
