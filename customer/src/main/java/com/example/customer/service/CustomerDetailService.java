package com.example.customer.service;

import java.util.List;

import com.example.customer.dto.CustomerDetailDTO;

public interface CustomerDetailService {
	CustomerDetailDTO createCustomer(CustomerDetailDTO dto);
	CustomerDetailDTO getCustomerById(Long id);
	List<CustomerDetailDTO> getAllCustomers();
	CustomerDetailDTO updateCustomer(Long id, CustomerDetailDTO dto);
	void deleteCustomer(Long id);

}
