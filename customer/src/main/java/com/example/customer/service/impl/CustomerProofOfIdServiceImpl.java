package com.example.customer.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerProofOfIdDTO;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.entity.CustomerProofOfIdEntity;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.repository.CustomerProofOfIdRepository;
import com.example.customer.service.CustomerProofOfIdService;

@Service
public class CustomerProofOfIdServiceImpl
        implements CustomerProofOfIdService {

    @Autowired
    private CustomerProofOfIdRepository repository;

    @Autowired
    private CustomerDetailRepository customerDetailRepository;

    @Override
    public CustomerProofOfIdDTO create(CustomerProofOfIdDTO dto) {

        CustomerDetailEntity customer =
                customerDetailRepository.findById(dto.getCustomerIdentifier())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerProofOfIdEntity entity = new CustomerProofOfIdEntity();
        entity.setCustomerProofOfIDType(dto.getCustomerProofOfIDType());
        entity.setCustomerProofOfIDValue(dto.getCustomerProofOfIDValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());
        entity.setCustomerDetail(customer);

        CustomerProofOfIdEntity saved = repository.save(entity);

        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public List<CustomerProofOfIdDTO> getByCustomer(Long customerId) {

        return repository
                .findByCustomerDetailCustId(customerId)
                .stream()
                .map(entity -> {
                    CustomerProofOfIdDTO dto = new CustomerProofOfIdDTO();
                    dto.setId(entity.getId());
                    dto.setCustomerProofOfIDType(entity.getCustomerProofOfIDType());
                    dto.setCustomerProofOfIDValue(entity.getCustomerProofOfIDValue());
                    dto.setEffectiveDate(entity.getEffectiveDate());
                    dto.setStartDate(entity.getStartDate());
                    dto.setEndDate(entity.getEndDate());
                    dto.setCustomerIdentifier(customerId);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public CustomerProofOfIdDTO update(Long id, CustomerProofOfIdDTO dto) {

        CustomerProofOfIdEntity entity =
                repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        entity.setCustomerProofOfIDType(dto.getCustomerProofOfIDType());
        entity.setCustomerProofOfIDValue(dto.getCustomerProofOfIDValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());

        repository.save(entity);

        dto.setId(id);
        return dto;
    }
}
