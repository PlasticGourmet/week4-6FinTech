package com.example.customer.service.impl;

import java.util.List;



import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.customer.dto.CustomerDetailDTO;
import com.example.customer.entity.CustomerDetailEntity;
import com.example.customer.repository.CustomerDetailRepository;
import com.example.customer.service.CustomerDetailService;

@Service
@Transactional
public class CustomerDetailServiceImpl implements CustomerDetailService {

    private final CustomerDetailRepository repo;

    public CustomerDetailServiceImpl(CustomerDetailRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @Override
    public CustomerDetailDTO createCustomer(CustomerDetailDTO dto) {

        CustomerDetailEntity entity = new CustomerDetailEntity();
        entity.setCustomerName(safeTrim(dto.getCustomerName()));
        entity.setGender(safeTrim(dto.getGender()));
        entity.setCustomerType(safeTrim(dto.getCustomerType()));
        entity.setCustomerDOB(dto.getCustomerDOB());
        entity.setCustomerPreferredLang(safeTrim(dto.getCustomerPreferredLanguage()));
        entity.setCustomerStatus(safeTrim(dto.getCustomerStatus()));
        entity.setCustomerCountryOfOrigin(safeTrim(dto.getCustomerCountryOfOrigin()));

        CustomerDetailEntity saved = repo.save(entity);
        return toDTO(saved);
    }

    // READ BY ID
    @Override
    @Transactional(readOnly = true)
    public CustomerDetailDTO getCustomerById(Long id) {
        CustomerDetailEntity entity = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));

        return toDTO(entity);
    }

    // READ ALL
    @Override
    @Transactional(readOnly = true)
    public List<CustomerDetailDTO> getAllCustomers() {
        return repo.findAll()
                   .stream()
                   .map(this::toDTO)
                   .toList();
    }

    // UPDATE
    @Override
    public CustomerDetailDTO updateCustomer(Long id, CustomerDetailDTO dto) {

        CustomerDetailEntity existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + id));

        if (dto.getCustomerName() != null && !dto.getCustomerName().trim().isEmpty()) {
            existing.setCustomerName(dto.getCustomerName().trim());
        }

        if (dto.getGender() != null && !dto.getGender().trim().isEmpty()) {
            existing.setGender(dto.getGender().trim());
        }

        if (dto.getCustomerType() != null && !dto.getCustomerType().trim().isEmpty()) {
            existing.setCustomerType(dto.getCustomerType().trim());
        }

        if (dto.getCustomerDOB() != null) {
            existing.setCustomerDOB(dto.getCustomerDOB());
        }

        if (dto.getCustomerPreferredLanguage() != null && !dto.getCustomerPreferredLanguage().trim().isEmpty()) {
            existing.setCustomerPreferredLang(dto.getCustomerPreferredLanguage().trim());
        }

        if (dto.getCustomerStatus() != null && !dto.getCustomerStatus().trim().isEmpty()) {
            existing.setCustomerStatus(dto.getCustomerStatus().trim());
        }

        if (dto.getCustomerCountryOfOrigin() != null && !dto.getCustomerCountryOfOrigin().trim().isEmpty()) {
            existing.setCustomerCountryOfOrigin(dto.getCustomerCountryOfOrigin().trim());
        }

        CustomerDetailEntity saved = repo.save(existing);
        return toDTO(saved);
    }

    // DELETE
    @Override
    public void deleteCustomer(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("Customer not found with id: " + id);
        }
        repo.deleteById(id);
    }

    // =========================
    // Helper methods
    // =========================

    private CustomerDetailDTO toDTO(CustomerDetailEntity e) {
        CustomerDetailDTO dto = new CustomerDetailDTO();
        dto.setCustId(e.getCustId());
        dto.setCustomerName(e.getCustomerName());
        dto.setGender(e.getGender());
        dto.setCustomerType(e.getCustomerType());
        dto.setCustomerDOB(e.getCustomerDOB());
        dto.setCustomerPreferredLanguage(e.getCustomerPreferredLang());
        dto.setCustomerStatus(e.getCustomerStatus());
        dto.setCustomerCountryOfOrigin(e.getCustomerCountryOfOrigin());
        return dto;
    }

    private String safeTrim(String s) {
        return (s == null) ? null : s.trim();
    }
}
