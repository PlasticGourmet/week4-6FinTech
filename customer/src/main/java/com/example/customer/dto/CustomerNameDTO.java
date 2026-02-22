package com.example.customer.dto;

import java.time.LocalDate;

public class CustomerNameDTO {

    private Long customerNameId;
    private String customerNameType;
    private String customerNameValue;
    private LocalDate effectiveDate;
    private Long customerIdentifier;
	public CustomerNameDTO(Long customerNameId, String customerNameType, String customerNameValue,
			LocalDate effectiveDate, Long customerIdentifier) {
		super();
		this.customerNameId = customerNameId;
		this.customerNameType = customerNameType;
		this.customerNameValue = customerNameValue;
		this.effectiveDate = effectiveDate;
		this.customerIdentifier = customerIdentifier;
	}

    // Getters and Setters
    public CustomerNameDTO() {
    	
    }

	public Long getCustomerNameId() {
		return customerNameId;
	}

	public void setCustomerNameId(Long customerNameId) {
		this.customerNameId = customerNameId;
	}

	public String getCustomerNameType() {
		return customerNameType;
	}

	public void setCustomerNameType(String customerNameType) {
		this.customerNameType = customerNameType;
	}

	public String getCustomerNameValue() {
		return customerNameValue;
	}

	public void setCustomerNameValue(String customerNameValue) {
		this.customerNameValue = customerNameValue;
	}

	public LocalDate getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(LocalDate effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public Long getCustomerIdentifier() {
		return customerIdentifier;
	}

	public void setCustomerIdentifier(Long customerIdentifier) {
		this.customerIdentifier = customerIdentifier;
	}
    
}
