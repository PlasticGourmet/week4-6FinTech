package com.example.customer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.CustomerContactInformationEntity;

public interface CustomerContactInformationRepository
        extends JpaRepository<CustomerContactInformationEntity, Long> {

    List<CustomerContactInformationEntity>
    findByCustomerDetailCustId(Long custId);
}
