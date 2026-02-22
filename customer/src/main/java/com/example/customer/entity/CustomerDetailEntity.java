package com.example.customer.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;


@Entity
@Table(name = "customer_details")
public class CustomerDetailEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long custId;
	
	@Column(nullable = false, length = 100)
	private String customerName;
	
	@Column(nullable = false, length = 30)
	private String gender;
	
	@Column(nullable = false, length = 50)
	private String customerType;
	
	@Column(nullable = false)
	private LocalDate customerDOB;
	
	@Column(nullable = false, length = 40)
	private String customerPreferredLang;
	
	@Column(nullable = false, length = 60)
	private String customerStatus;
	
	@Column(nullable = false, length = 40)
	private String customerCountryOfOrigin;
	
	@OneToOne(
		mappedBy = "customer",	
		cascade = CascadeType.ALL,
		orphanRemoval = true
		
	)
	private CustomerIdentificationEntity identification;
	
	@ManyToOne
	@JoinColumn(name = "customer_classification_id")
	private CustomerClassificationTypeEntity customerClassificationType;
	
	@OneToMany(mappedBy = "customerDetail")
	private List<CustomerProofOfIdEntity> proofs;

	@OneToMany(mappedBy = "customerDetail")
	private List<CustomerContactInformationEntity> contacts;

	@OneToMany(mappedBy = "customerDetail")
	private List<CustomerAddressEntity> addresses;

	
	public CustomerDetailEntity() {
		
	}

	public CustomerDetailEntity(Long custId, String customerName, String gender, String customerType,
			LocalDate customerDOB, String customerPreferredLang, String customerStatus,
			String customerCountryOfOrigin) {
		super();
		this.custId = custId;
		this.customerName = customerName;
		this.gender = gender;
		this.customerType = customerType;
		this.customerDOB = customerDOB;
		this.customerPreferredLang = customerPreferredLang;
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

	public String getCustomerPreferredLang() {
		return customerPreferredLang;
	}

	public void setCustomerPreferredLang(String customerPreferredLang) {
		this.customerPreferredLang = customerPreferredLang;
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
