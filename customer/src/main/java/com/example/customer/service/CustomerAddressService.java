package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerAddressDTO;

public interface CustomerAddressService {

    CustomerAddressDTO create(CustomerAddressDTO dto);

    List<CustomerAddressDTO> getByCustomer(Long customerId);

    CustomerAddressDTO update(Long id, CustomerAddressDTO dto);
}
