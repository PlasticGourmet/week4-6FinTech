package com.example.customer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.CustomerProofOfIdEntity;

public interface CustomerProofOfIdRepository
        extends JpaRepository<CustomerProofOfIdEntity, Long> {

    List<CustomerProofOfIdEntity>
    findByCustomerDetailCustId(Long custId);
}
