package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerContactInformationDTO;

public interface CustomerContactInformationService {

    CustomerContactInformationDTO create(CustomerContactInformationDTO dto);

    List<CustomerContactInformationDTO> getByCustomer(Long customerId);

    CustomerContactInformationDTO update(Long id, CustomerContactInformationDTO dto);
}
