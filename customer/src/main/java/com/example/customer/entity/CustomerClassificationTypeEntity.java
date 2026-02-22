package com.example.customer.entity;

import jakarta.persistence.*;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "customer_classification_type")
public class CustomerClassificationTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerClassificationID;

    private String customerClassificationType;
    private String customerClassificationValue;
    private String effectiveDate;

    @OneToMany(mappedBy = "customerClassificationType")
    @JsonIgnore
    private List<CustomerDetailEntity> customers;
    
    @OneToMany(mappedBy = "customerClassificationType")
    private List<CustomerAddressEntity> addresses;

    
    public CustomerClassificationTypeEntity() {
    	
    }

	public CustomerClassificationTypeEntity(Long customerClassificationID, String customerClassificationType,
			String customerClassificationValue, String effectiveDate, List<CustomerDetailEntity> customers) {
		super();
		this.customerClassificationID = customerClassificationID;
		this.customerClassificationType = customerClassificationType;
		this.customerClassificationValue = customerClassificationValue;
		this.effectiveDate = effectiveDate;
		this.customers = customers;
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

	public List<CustomerDetailEntity> getCustomers() {
		return customers;
	}

	public void setCustomers(List<CustomerDetailEntity> customers) {
		this.customers = customers;
	}

    // Getters and Setters
    
}
