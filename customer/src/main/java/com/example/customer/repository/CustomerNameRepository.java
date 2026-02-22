package com.example.customer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.CustomerNameEntity;

public interface CustomerNameRepository
        extends JpaRepository<CustomerNameEntity, Long> {

    List<CustomerNameEntity>
    findByCustomerDetailCustId(Long custId);
}
