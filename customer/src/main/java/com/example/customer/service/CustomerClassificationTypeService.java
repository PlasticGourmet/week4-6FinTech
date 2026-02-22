package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerClassificationTypeDTO;

public interface CustomerClassificationTypeService {

    CustomerClassificationTypeDTO create(CustomerClassificationTypeDTO dto);

    List<CustomerClassificationTypeDTO> getAll();

    CustomerClassificationTypeDTO update(Long id,
            CustomerClassificationTypeDTO dto);
}
