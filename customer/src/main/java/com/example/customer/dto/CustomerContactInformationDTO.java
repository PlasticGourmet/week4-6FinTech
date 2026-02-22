package com.example.customer.dto;

import java.time.LocalDate;

public class CustomerContactInformationDTO {

    private Long id;
    private String customerContactType;
    private String customerContactValue;
    private LocalDate effectiveDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long customerIdentifier;
	public CustomerContactInformationDTO(Long id, String customerContactType, String customerContactValue,
			LocalDate effectiveDate, LocalDate startDate, LocalDate endDate, Long customerIdentifier) {
		super();
		this.id = id;
		this.customerContactType = customerContactType;
		this.customerContactValue = customerContactValue;
		this.effectiveDate = effectiveDate;
		this.startDate = startDate;
		this.endDate = endDate;
		this.customerIdentifier = customerIdentifier;
	}

	public CustomerContactInformationDTO() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerContactType() {
		return customerContactType;
	}

	public void setCustomerContactType(String customerContactType) {
		this.customerContactType = customerContactType;
	}

	public String getCustomerContactValue() {
		return customerContactValue;
	}

	public void setCustomerContactValue(String customerContactValue) {
		this.customerContactValue = customerContactValue;
	}

	public LocalDate getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(LocalDate effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public Long getCustomerIdentifier() {
		return customerIdentifier;
	}

	public void setCustomerIdentifier(Long customerIdentifier) {
		this.customerIdentifier = customerIdentifier;
	}
	
}
