package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.CustomerClassificationTypeEntity;

public interface CustomerClassificationTypeRepository
        extends JpaRepository<CustomerClassificationTypeEntity, Long> {
}
