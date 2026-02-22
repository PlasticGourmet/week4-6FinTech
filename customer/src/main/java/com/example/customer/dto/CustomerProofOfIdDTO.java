package com.example.customer.dto;

import java.time.LocalDate;

public class CustomerProofOfIdDTO {

    private Long id;
    private String customerProofOfIDType;
    private String customerProofOfIDValue;
    private LocalDate effectiveDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long customerIdentifier;
	public CustomerProofOfIdDTO(Long id, String customerProofOfIDType, String customerProofOfIDValue,
			LocalDate effectiveDate, LocalDate startDate, LocalDate endDate, Long customerIdentifier) {
		super();
		this.id = id;
		this.customerProofOfIDType = customerProofOfIDType;
		this.customerProofOfIDValue = customerProofOfIDValue;
		this.effectiveDate = effectiveDate;
		this.startDate = startDate;
		this.endDate = endDate;
		this.customerIdentifier = customerIdentifier;
	}

	public CustomerProofOfIdDTO() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerProofOfIDType() {
		return customerProofOfIDType;
	}

	public void setCustomerProofOfIDType(String customerProofOfIDType) {
		this.customerProofOfIDType = customerProofOfIDType;
	}

	public String getCustomerProofOfIDValue() {
		return customerProofOfIDValue;
	}

	public void setCustomerProofOfIDValue(String customerProofOfIDValue) {
		this.customerProofOfIDValue = customerProofOfIDValue;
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
