package com.example.customer.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerClassificationTypeDTO;
import com.example.customer.entity.CustomerClassificationTypeEntity;
import com.example.customer.repository.CustomerClassificationTypeRepository;
import com.example.customer.service.CustomerClassificationTypeService;


@Service
public class CustomerClassificationTypeServiceImpl
        implements CustomerClassificationTypeService {

    @Autowired
    private CustomerClassificationTypeRepository repository;

    @Override
    public CustomerClassificationTypeDTO create(
            CustomerClassificationTypeDTO dto) {

        CustomerClassificationTypeEntity entity = new CustomerClassificationTypeEntity();

        entity.setCustomerClassificationType(
                dto.getCustomerClassificationType());
        entity.setCustomerClassificationValue(
                dto.getCustomerClassificationValue());
        entity.setEffectiveDate(dto.getEffectiveDate());

        CustomerClassificationTypeEntity saved =
                repository.save(entity);

        dto.setCustomerClassificationID(
                saved.getCustomerClassificationID());

        return dto;
    }

    @Override
    public List<CustomerClassificationTypeDTO> getAll() {

        return repository.findAll().stream().map(entity -> {

            CustomerClassificationTypeDTO dto =
                    new CustomerClassificationTypeDTO();

            dto.setCustomerClassificationID(
                    entity.getCustomerClassificationID());
            dto.setCustomerClassificationType(
                    entity.getCustomerClassificationType());
            dto.setCustomerClassificationValue(
                    entity.getCustomerClassificationValue());
            dto.setEffectiveDate(entity.getEffectiveDate());

            return dto;

        }).toList();
    }

    @Override
    public CustomerClassificationTypeDTO update(
            Long id,
            CustomerClassificationTypeDTO dto) {

        CustomerClassificationTypeEntity entity =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Not found"));

        entity.setCustomerClassificationType(
                dto.getCustomerClassificationType());
        entity.setCustomerClassificationValue(
                dto.getCustomerClassificationValue());
        entity.setEffectiveDate(dto.getEffectiveDate());

        repository.save(entity);

        dto.setCustomerClassificationID(id);

        return dto;
    }
}
