package com.example.customer.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.customer.dto.CustomerAddressDTO;
import com.example.customer.entity.CustomerAddressEntity;
import com.example.customer.entity.CustomerClassificationTypeEntity;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.entity.CustomerNameEntity;
import com.example.customer.repository.CustomerAddressRepository;
import com.example.customer.repository.CustomerClassificationTypeRepository;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.repository.CustomerNameRepository;
import com.example.customer.service.CustomerAddressService;

@Service
public class CustomerAddressServiceImpl
        implements CustomerAddressService {

    @Autowired
    private CustomerAddressRepository repository;

    @Autowired
    private CustomerDetailRepository customerDetailRepository;

    @Autowired
    private CustomerClassificationTypeRepository classificationRepository;

    @Autowired
    private CustomerNameRepository customerNameRepository;

    // ================= CREATE =================
    @Override
    public CustomerAddressDTO create(CustomerAddressDTO dto) {

        CustomerDetailEntity customer =
                customerDetailRepository.findById(dto.getCustomerIdentifier())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        CustomerClassificationTypeEntity classification =
                classificationRepository.findById(dto.getCustomerClassificationId())
                .orElseThrow(() ->
                        new RuntimeException("Classification not found"));

        List<CustomerNameEntity> names =
                customerNameRepository.findAllById(dto.getCustomerNameIds());

        CustomerAddressEntity entity = new CustomerAddressEntity();
        entity.setCustomerAddressType(dto.getCustomerAddressType());
        entity.setCustomerAddressValue(dto.getCustomerAddressValue());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setCustomerDetail(customer);
        entity.setCustomerClassificationType(classification);
        entity.setCustomerNames(names);

        CustomerAddressEntity saved = repository.save(entity);

        dto.setId(saved.getId());
        return dto;
    }

    // ================= GET BY CUSTOMER =================
    @Override
    public List<CustomerAddressDTO> getByCustomer(Long customerId) {

        return repository
                .findByCustomerDetailCustId(customerId)

                .stream()
                .map(entity -> {

                    CustomerAddressDTO dto = new CustomerAddressDTO();

                    dto.setId(entity.getId());
                    dto.setCustomerAddressType(entity.getCustomerAddressType());
                    dto.setCustomerAddressValue(entity.getCustomerAddressValue());
                    dto.setEffectiveDate(entity.getEffectiveDate());
                    dto.setCustomerIdentifier(customerId);

                    if (entity.getCustomerClassificationType() != null) {
                        dto.setCustomerClassificationId(
                                entity.getCustomerClassificationType()
                                        .getCustomerClassificationID());
                    }

                    dto.setCustomerNameIds(
                            entity.getCustomerNames()
                                    .stream()
                                    .map(name -> name.getCustomerNameId())
                                    .collect(Collectors.toList())
                    );

                    return dto;

                })
                .collect(Collectors.toList());
    }

    // ================= UPDATE =================
    @Override
    public CustomerAddressDTO update(Long id,
                                     CustomerAddressDTO dto) {

        CustomerAddressEntity entity =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Address not found"));

        entity.setCustomerAddressType(dto.getCustomerAddressType());
        entity.setCustomerAddressValue(dto.getCustomerAddressValue());
        entity.setEffectiveDate(dto.getEffectiveDate());

        if (dto.getCustomerClassificationId() != null) {
            CustomerClassificationTypeEntity classification =
                    classificationRepository.findById(dto.getCustomerClassificationId())
                    .orElseThrow(() ->
                            new RuntimeException("Classification not found"));

            entity.setCustomerClassificationType(classification);
        }

        if (dto.getCustomerNameIds() != null) {
            List<CustomerNameEntity> names =
                    customerNameRepository.findAllById(dto.getCustomerNameIds());
            entity.setCustomerNames(names);
        }

        repository.save(entity);

        dto.setId(id);
        return dto;
    }
}
