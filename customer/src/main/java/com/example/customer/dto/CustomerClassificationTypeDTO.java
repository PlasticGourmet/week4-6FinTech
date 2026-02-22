package com.example.customer.dto;

public class CustomerClassificationTypeDTO {

    private Long customerClassificationID;
    private String customerClassificationType;
    private String customerClassificationValue;
    private String effectiveDate;
	public CustomerClassificationTypeDTO(Long customerClassificationID, String customerClassificationType,
			String customerClassificationValue, String effectiveDate) {
		super();
		this.customerClassificationID = customerClassificationID;
		this.customerClassificationType = customerClassificationType;
		this.customerClassificationValue = customerClassificationValue;
		this.effectiveDate = effectiveDate;
	}
	
	public CustomerClassificationTypeDTO() {
		
	}
	public Long getCustomerClassificationID() {
		return customerClassificationID;
	}
	public void setCustomerClassificationID(Long customerClassificationID) {
		this.customerClassificationID = customerClassificationID;
	}
	public String getCustomerClassificationType() {
		return customerClassificationType;
	}
	public void setCustomerClassificationType(String customerClassificationType) {
		this.customerClassificationType = customerClassificationType;
	}
	public String getCustomerClassificationValue() {
		return customerClassificationValue;
	}
	public void setCustomerClassificationValue(String customerClassificationValue) {
		this.customerClassificationValue = customerClassificationValue;
	}
	public String getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

    // Getters and Setters
    
}
