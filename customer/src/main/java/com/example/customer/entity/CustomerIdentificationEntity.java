package com.example.customer.entity;

import java.time.LocalDate;


import jakarta.persistence.*;

@Entity 
@Table(name = "customer_identification")
public class CustomerIdentificationEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long identificationId;
	
	@Column(nullable = false , length= 100)
	private String custIdentificationType;
	
	@Column(nullable = false , length = 100)
	private String custIdentificationItem;
	
	@Column(nullable = false )
	private LocalDate effectiveDate;
	
	@OneToOne
	@JoinColumn(
	  name ="customer_identifier",
	  nullable = false,
	  unique = true
			
			
	)
	private CustomerDetailEntity customer;
	
	public CustomerIdentificationEntity() {
		
	}	
	

	public CustomerIdentificationEntity(Long identificationId, String custIdentificationType, String custIdentificationItem,
			LocalDate effectiveDate, CustomerDetailEntity customer) {
		super();
		this.identificationId = identificationId;
		this.custIdentificationType = custIdentificationType;
		this.custIdentificationItem = custIdentificationItem;
		this.effectiveDate = effectiveDate;
		this.customer = customer;
	}

	public Long getCustId() {
		return identificationId;
	}

	public void setCustId(Long custId) {
		this.identificationId = custId;
	}

	public String getCustIdentificationType() {
		return custIdentificationType;
	}

	public void setCustIdentificationType(String custIdentificationType) {
		this.custIdentificationType = custIdentificationType;
	}

	public String getCustIdentificationItem() {
		return custIdentificationItem;
	}

	public void setCustIdentificationItem(String custIdentificationItem) {
		this.custIdentificationItem = custIdentificationItem;
	}

	public LocalDate getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(LocalDate effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public CustomerDetailEntity getCustomer() {
		return customer;
	}

	public void setCustomer(CustomerDetailEntity customer) {
		this.customer = customer;
	}
	
}
