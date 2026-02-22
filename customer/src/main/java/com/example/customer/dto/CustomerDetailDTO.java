package com.example.customer.dto;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public class CustomerDetailDTO {
	
	private Long custId;
	
	@NotBlank(message = "Customer name is required.")
	private String customerName;
	
	@NotBlank(message = "Customer gender is required.")
	private String gender;
	
	@NotBlank(message = "Customer type is required.")
	private String customerType;
	
	@NotNull(message = "Customer Date of Birth is required.")
	@Past(message = "Customer Date of Birth shoulld be in the past.")
	private LocalDate customerDOB;
	
	@NotBlank(message = "Customer preferred language is required.")
	private String customerPreferredLanguage;
	
	@NotBlank(message = "Customer status is required.")
	private String customerStatus;
	
	@NotBlank(message = "Customer Country of Origin is required.")
	private String customerCountryOfOrigin;
	
	public CustomerDetailDTO() {
		
	}

	public CustomerDetailDTO(Long custId, @NotBlank(message = "Customer name is required.") String customerName,
			@NotBlank(message = "Customer gender is required.") String gender,
			@NotBlank(message = "Customer type is required.") String customerType,
			@NotNull(message = "Customer Date of Birth is required.") @Past(message = "Customer Date of Birth is required.")LocalDate customerDOB,
			@NotBlank(message = "Customer preferred language is required.") String customerPreferredLanguage,
			@NotBlank(message = "Customer status is required.") String customerStatus,
			@NotBlank(message = "Customer Country of Origin is required.") String customerCountryOfOrigin) {
		super();
		this.custId = custId;
		this.customerName = customerName;
		this.gender = gender;
		this.customerType = customerType;
		this.customerDOB = customerDOB;
		this.customerPreferredLanguage = customerPreferredLanguage;
		this.customerStatus = customerStatus;
		this.customerCountryOfOrigin = customerCountryOfOrigin;
	}

	public Long getCustId() {
		return custId;
	}

	public void setCustId(Long custId) {
		this.custId = custId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public LocalDate getCustomerDOB() {
		return customerDOB;
	}

	public void setCustomerDOB(LocalDate customerDOB) {
		this.customerDOB = customerDOB;
	}

	public String getCustomerPreferredLanguage() {
		return customerPreferredLanguage;
	}

	public void setCustomerPreferredLanguage(String customerPreferredLanguage) {
		this.customerPreferredLanguage = customerPreferredLanguage;
	}

	public String getCustomerStatus() {
		return customerStatus;
	}

	public void setCustomerStatus(String customerStatus) {
		this.customerStatus = customerStatus;
	}

	public String getCustomerCountryOfOrigin() {
		return customerCountryOfOrigin;
	}

	public void setCustomerCountryOfOrigin(String customerCountryOfOrigin) {
		this.customerCountryOfOrigin = customerCountryOfOrigin;
	}
	
	
}
