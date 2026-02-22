package com.example.customer.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.customer.entity.CustomerIdentificationEntity;

public interface CustomerIdentificationRepository extends JpaRepository<CustomerIdentificationEntity,Long>{
	Optional<CustomerIdentificationEntity> findByCustomerCustId(Long custId);

}
