package com.example.customer.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "customer_contact_information")
public class CustomerContactInformationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerContactType;
    private String customerContactValue;
    private LocalDate effectiveDate;
    private LocalDate startDate;
    private LocalDate endDate;

    // MANY contacts → ONE customer
    @ManyToOne
    @JoinColumn(name = "customer_identifier", nullable = false)
    private CustomerDetailEntity customerDetail;

    public CustomerContactInformationEntity() {}

	public CustomerContactInformationEntity(Long id, String customerContactType, String customerContactValue,
			LocalDate effectiveDate, LocalDate startDate, LocalDate endDate, CustomerDetailEntity customerDetail) {
		super();
		this.id = id;
		this.customerContactType = customerContactType;
		this.customerContactValue = customerContactValue;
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

	public String getCustomerContactType() {
		return customerContactType;
	}

	public void setCustomerContactType(String customerContactType) {
		this.customerContactType = customerContactType;
	}

	public String getCustomerContactValue() {
		return customerContactValue;
	}

	public void setCustomerContactValue(String customerContactValue) {
		this.customerContactValue = customerContactValue;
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
