package com.example.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.customer.entity.CustomerDetailEntity;

public interface CustomerDetailRepository extends JpaRepository<CustomerDetailEntity,Long> {

}
