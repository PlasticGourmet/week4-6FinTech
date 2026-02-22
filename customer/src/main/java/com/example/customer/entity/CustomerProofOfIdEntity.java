package com.example.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "customer_proof_of_id")
public class CustomerProofOfIdEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerProofOfIDType;
    private String customerProofOfIDValue;
    private LocalDate effectiveDate;
    private LocalDate startDate;
    private LocalDate endDate;

    // MANY proofs → ONE customer
    @ManyToOne
    @JoinColumn(name = "customer_identifier", nullable = false)
    private CustomerDetailEntity customerDetail;

    public CustomerProofOfIdEntity() {}

	public CustomerProofOfIdEntity(Long id, String customerProofOfIDType, String customerProofOfIDValue,
			LocalDate effectiveDate, LocalDate startDate, LocalDate endDate, CustomerDetailEntity customerDetail) {
		super();
		this.id = id;
		this.customerProofOfIDType = customerProofOfIDType;
		this.customerProofOfIDValue = customerProofOfIDValue;
		this.effectiveDate = effectiveDate;
		this.startDate = startDate;
		this.endDate = endDate;
		this.customerDetail = customerDetail;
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

	public CustomerDetailEntity getCustomerDetail() {
		return customerDetail;
	}

	public void setCustomerDetail(CustomerDetailEntity customerDetail) {
		this.customerDetail = customerDetail;
	}

    // getters & setters
    
}
