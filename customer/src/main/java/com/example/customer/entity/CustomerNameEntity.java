package com.example.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "customer_name")
public class CustomerNameEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerNameId;

    private String customerNameType;
    private String customerNameValue;
    private LocalDate effectiveDate;

    @ManyToOne
    @JoinColumn(name = "customer_identifier", nullable = false)
    private CustomerDetailEntity customerDetail;
    
    @ManyToMany(mappedBy = "customerNames")
    private List<CustomerAddressEntity> addresses;


	public CustomerNameEntity(Long customerNameId, String customerNameType, String customerNameValue,
			LocalDate effectiveDate, CustomerDetailEntity customerDetail) {
		super();
		this.customerNameId = customerNameId;
		this.customerNameType = customerNameType;
		this.customerNameValue = customerNameValue;
		this.effectiveDate = effectiveDate;
		this.customerDetail = customerDetail;
	}

    public CustomerNameEntity() {
    	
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

	public CustomerDetailEntity getCustomerDetail() {
		return customerDetail;
	}

	public void setCustomerDetail(CustomerDetailEntity customerDetail) {
		this.customerDetail = customerDetail;
	}
    
    
}
