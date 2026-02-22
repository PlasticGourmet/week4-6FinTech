package com.example.customer.dto;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CustomerIdentificationDTO {
	
	private Long identificationId;
	
	@NotBlank(message = "Customer identification type is required.")
	private String customerIdentificationType;
	
	@NotBlank(message = "Customer identification item is required.")
	private String customerIdentificationItem;
	
	@NotNull(message = "Effective date is required.")
	private LocalDate effectiveDate;
	
	public CustomerIdentificationDTO() {
		
	}

	public CustomerIdentificationDTO(Long identificationId,
			@NotBlank(message = "Customer identification type is required.") String customerIdentificationType,
			@NotBlank(message = "Customer identification item is required.") String customerIdentificationItem,
			@NotNull(message = "Effective date is required.") LocalDate effectiveDate) {
		super();
		this.identificationId = identificationId;
		this.customerIdentificationType = customerIdentificationType;
		this.customerIdentificationItem = customerIdentificationItem;
		this.effectiveDate = effectiveDate;
	}

	public Long getIdentificationId() {
		return identificationId;
	}

	public void setIdentificationId(Long identificationId) {
		this.identificationId = identificationId;
	}

	public String getCustomerIdentificationType() {
		return customerIdentificationType;
	}

	public void setCustomerIdentificationType(String customerIdentificationType) {
		this.customerIdentificationType = customerIdentificationType;
	}

	public String getCustomerIdentificationItem() {
		return customerIdentificationItem;
	}

	public void setCustomerIdentificationItem(String customerIdentificationItem) {
		this.customerIdentificationItem = customerIdentificationItem;
	}

	public LocalDate getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(LocalDate effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	

}
