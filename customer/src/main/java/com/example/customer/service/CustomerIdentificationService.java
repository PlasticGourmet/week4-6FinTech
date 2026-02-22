package com.example.customer.service;

import com.example.customer.dto.CustomerIdentificationDTO;

public interface CustomerIdentificationService {
	CustomerIdentificationDTO addIdentification(Long customerId,CustomerIdentificationDTO dto);
	CustomerIdentificationDTO getIdentificationByCustomerId(Long customerId);
	CustomerIdentificationDTO updateIdentification(Long CustomerId, CustomerIdentificationDTO dto);
	void deleteIdentification(Long customerId);

}
