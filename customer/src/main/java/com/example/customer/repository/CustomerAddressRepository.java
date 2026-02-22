package com.example.customer.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.customer.entity.CustomerAddressEntity;

public interface CustomerAddressRepository
        extends JpaRepository<CustomerAddressEntity, Long> {

    List<CustomerAddressEntity>
    findByCustomerDetailCustId(Long custId);
}
