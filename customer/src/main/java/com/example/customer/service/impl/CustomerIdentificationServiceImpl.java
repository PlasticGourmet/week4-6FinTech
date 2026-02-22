package com.example.customer.service.impl;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;

import com.example.customer.dto.CustomerIdentificationDTO;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.entity.CustomerIdentificationEntity;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.repository.CustomerIdentificationRepository;
import com.example.customer.service.CustomerIdentificationService;

@Service
@Transactional
public class CustomerIdentificationServiceImpl implements CustomerIdentificationService {

    private final CustomerIdentificationRepository identificationRepo;
    private final CustomerDetailRepository customerRepo;

    public CustomerIdentificationServiceImpl(
            CustomerIdentificationRepository identificationRepo,
            CustomerDetailRepository customerRepo) {
        this.identificationRepo = identificationRepo;
        this.customerRepo = customerRepo;
    }

    // =========================
    // ADD IDENTIFICATION
    // =========================
    @Override
    public CustomerIdentificationDTO addIdentification(Long customerId,
                                                       CustomerIdentificationDTO dto) {

        CustomerDetailEntity customer = findCustomer(customerId);

        CustomerIdentificationEntity entity = new CustomerIdentificationEntity();
        entity.setCustIdentificationType(dto.getCustomerIdentificationType());
        entity.setCustIdentificationItem(dto.getCustomerIdentificationItem());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setCustomer(customer);

        CustomerIdentificationEntity saved = identificationRepo.save(entity);

        return toDTO(saved);
    }

    // =========================
    // GET BY CUSTOMER ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public CustomerIdentificationDTO getIdentificationByCustomerId(Long customerId) {

        CustomerIdentificationEntity entity =
                identificationRepo.findByCustomerCustId(customerId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Identification not found for customer id: " + customerId));

        return toDTO(entity);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public CustomerIdentificationDTO updateIdentification(Long customerId,
                                                          CustomerIdentificationDTO dto) {

        CustomerIdentificationEntity existing =
                identificationRepo.findByCustomerCustId(customerId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Identification not found for customer id: " + customerId));

        if (dto.getCustomerIdentificationType() != null)
            existing.setCustIdentificationType(dto.getCustomerIdentificationType());

        if (dto.getCustomerIdentificationItem() != null)
            existing.setCustIdentificationItem(dto.getCustomerIdentificationItem());

        if (dto.getEffectiveDate() != null)
            existing.setEffectiveDate(dto.getEffectiveDate());

        return toDTO(existing);
    }

    // =========================
    // DELETE
    // =========================
    @Override
    public void deleteIdentification(Long customerId) {

        CustomerIdentificationEntity entity =
                identificationRepo.findByCustomerCustId(customerId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Identification not found for customer id: " + customerId));

        identificationRepo.delete(entity);
    }

    // =========================
    // Helper Methods
    // =========================

    private CustomerDetailEntity findCustomer(Long customerId) {
        return customerRepo.findById(customerId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Customer not found with id: " + customerId));
    }

    private CustomerIdentificationDTO toDTO(CustomerIdentificationEntity e) {

        CustomerIdentificationDTO dto = new CustomerIdentificationDTO();

        dto.setIdentificationId(e.getCustId());
        dto.setCustomerIdentificationType(e.getCustIdentificationType());
        dto.setCustomerIdentificationItem(e.getCustIdentificationItem());
        dto.setEffectiveDate(e.getEffectiveDate());

        return dto;
    }
}
