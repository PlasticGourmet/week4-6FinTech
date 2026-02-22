package com.example.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "customer_address")
public class CustomerAddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerAddressType;
    private String customerAddressValue;
    private LocalDate effectiveDate;

    // MANY addresses → ONE customer
    @ManyToOne
    @JoinColumn(name = "customer_identifier", nullable = false)
    private CustomerDetailEntity customerDetail;

    // MANY addresses → ONE classification
    @ManyToOne
    @JoinColumn(name = "customer_classification_id")
    private CustomerClassificationTypeEntity customerClassificationType;

    // MANY-TO-MANY with CustomerName
    @ManyToMany
    @JoinTable(
        name = "customer_name_address_mapping",
        joinColumns = @JoinColumn(name = "address_id"),
        inverseJoinColumns = @JoinColumn(name = "customer_name_id")
    )
    private List<CustomerNameEntity> customerNames;

    public CustomerAddressEntity() {}

	public CustomerAddressEntity(Long id, String customerAddressType, String customerAddressValue,
			LocalDate effectiveDate, CustomerDetailEntity customerDetail,
			CustomerClassificationTypeEntity customerClassificationType, List<CustomerNameEntity> customerNames) {
		super();
		this.id = id;
		this.customerAddressType = customerAddressType;
		this.customerAddressValue = customerAddressValue;
		this.effectiveDate = effectiveDate;
		this.customerDetail = customerDetail;
		this.customerClassificationType = customerClassificationType;
		this.customerNames = customerNames;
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

	public CustomerDetailEntity getCustomerDetail() {
		return customerDetail;
	}

	public void setCustomerDetail(CustomerDetailEntity customerDetail) {
		this.customerDetail = customerDetail;
	}

	public CustomerClassificationTypeEntity getCustomerClassificationType() {
		return customerClassificationType;
	}

	public void setCustomerClassificationType(CustomerClassificationTypeEntity customerClassificationType) {
		this.customerClassificationType = customerClassificationType;
	}

	public List<CustomerNameEntity> getCustomerNames() {
		return customerNames;
	}

	public void setCustomerNames(List<CustomerNameEntity> customerNames) {
		this.customerNames = customerNames;
	}

    // getters & setters
    
}
