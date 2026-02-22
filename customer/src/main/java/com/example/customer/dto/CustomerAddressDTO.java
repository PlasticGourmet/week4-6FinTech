package com.example.customer.dto;

import java.time.LocalDate;
import java.util.List;

public class CustomerAddressDTO {

    private Long id;
    private String customerAddressType;
    private String customerAddressValue;
    private LocalDate effectiveDate;

    private Long customerIdentifier;
    private Long customerClassificationId;
    private List<Long> customerNameIds;
	public CustomerAddressDTO(Long id, String customerAddressType, String customerAddressValue, LocalDate effectiveDate,
			Long customerIdentifier, Long customerClassificationId, List<Long> customerNameIds) {
		super();
		this.id = id;
		this.customerAddressType = customerAddressType;
		this.customerAddressValue = customerAddressValue;
		this.effectiveDate = effectiveDate;
		this.customerIdentifier = customerIdentifier;
		this.customerClassificationId = customerClassificationId;
		this.customerNameIds = customerNameIds;
	}
	
	public CustomerAddressDTO() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerAddressType() {
		return customerAddressType;
	}

	public void setCustomerAddressType(String customerAddressType) {
		this.customerAddressType = customerAddressType;
	}

	public String getCustomerAddressValue() {
		return customerAddressValue;
	}

	public void setCustomerAddressValue(String customerAddressValue) {
		this.customerAddressValue = customerAddressValue;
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

	public Long getCustomerClassificationId() {
		return customerClassificationId;
	}

	public void setCustomerClassificationId(Long customerClassificationId) {
		this.customerClassificationId = customerClassificationId;
	}

	public List<Long> getCustomerNameIds() {
		return customerNameIds;
	}

	public void setCustomerNameIds(List<Long> customerNameIds) {
		this.customerNameIds = customerNameIds;
	}

    
}
