package com.example.customer.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerNameDTO;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.entity.CustomerNameEntity;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.repository.CustomerNameRepository;
import com.example.customer.service.CustomerNameService;

@Service
public class CustomerNameServiceImpl implements CustomerNameService {

    @Autowired
    private CustomerNameRepository repository;

    @Autowired
    private CustomerDetailRepository customerDetailRepository;

    @Override
    public CustomerNameDTO create(CustomerNameDTO dto) {

        CustomerDetailEntity customer =
                customerDetailRepository.findById(
                        dto.getCustomerIdentifier())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        CustomerNameEntity entity = new CustomerNameEntity();
        entity.setCustomerNameType(dto.getCustomerNameType());
        entity.setCustomerNameValue(dto.getCustomerNameValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setCustomerDetail(customer);

        CustomerNameEntity saved = repository.save(entity);

        dto.setCustomerNameId(saved.getCustomerNameId());

        return dto;
    }

    @Override
    public List<CustomerNameDTO> getByCustomer(Long customerId) {

        return repository
                .findByCustomerDetailCustId(customerId)
                .stream()
                .map(entity -> {

                    CustomerNameDTO dto =
                            new CustomerNameDTO();

                    dto.setCustomerNameId(
                            entity.getCustomerNameId());
                    dto.setCustomerNameType(
                            entity.getCustomerNameType());
                    dto.setCustomerNameValue(
                            entity.getCustomerNameValue());
                    dto.setEffectiveDate(
                            entity.getEffectiveDate());
                    dto.setCustomerIdentifier(customerId);

                    return dto;

                }).toList();
    }

    @Override
    public CustomerNameDTO update(Long id,
            CustomerNameDTO dto) {

        CustomerNameEntity entity =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Not found"));

        entity.setCustomerNameType(dto.getCustomerNameType());
        entity.setCustomerNameValue(dto.getCustomerNameValue());
        entity.setEffectiveDate(dto.getEffectiveDate());

        repository.save(entity);

        dto.setCustomerNameId(id);

        return dto;
    }
}
