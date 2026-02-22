package com.example.customer.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerContactInformationDTO;
import com.example.customer.entity.CustomerContactInformationEntity;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.repository.CustomerContactInformationRepository;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.service.CustomerContactInformationService;

@Service
public class CustomerContactInformationServiceImpl
        implements CustomerContactInformationService {

    @Autowired
    private CustomerContactInformationRepository repository;

    @Autowired
    private CustomerDetailRepository customerDetailRepository;

    @Override
    public CustomerContactInformationDTO create(
            CustomerContactInformationDTO dto) {

        CustomerDetailEntity customer =
                customerDetailRepository.findById(dto.getCustomerIdentifier())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        CustomerContactInformationEntity entity =
                new CustomerContactInformationEntity();

        entity.setCustomerContactType(dto.getCustomerContactType());
        entity.setCustomerContactValue(dto.getCustomerContactValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setCustomerDetail(customer);

        CustomerContactInformationEntity saved =
                repository.save(entity);

        dto.setId(saved.getId());

        return dto;
    }

    @Override
    public List<CustomerContactInformationDTO> getByCustomer(
            Long customerId) {

        return repository
                .findByCustomerDetailCustId(customerId)

                .stream()
                .map(entity -> {

                    CustomerContactInformationDTO dto =
                            new CustomerContactInformationDTO();

                    dto.setId(entity.getId());
                    dto.setCustomerContactType(
                            entity.getCustomerContactType());
                    dto.setCustomerContactValue(
                            entity.getCustomerContactValue());
                    dto.setEffectiveDate(entity.getEffectiveDate());
                    dto.setStartDate(entity.getStartDate());
                    dto.setEndDate(entity.getEndDate());
                    dto.setCustomerIdentifier(customerId);

                    return dto;

                })
                .collect(Collectors.toList());
    }

    @Override
    public CustomerContactInformationDTO update(
            Long id,
            CustomerContactInformationDTO dto) {

        CustomerContactInformationEntity entity =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Contact not found"));

        entity.setCustomerContactType(dto.getCustomerContactType());
        entity.setCustomerContactValue(dto.getCustomerContactValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());

        repository.save(entity);

        dto.setId(id);

        return dto;
    }
}
