package com.BillingService.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "billings")
public class Billing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long appointmentId;

    private Double amount;

    private String paymentStatus; 

    private LocalDateTime billingDate;

    private LocalDateTime paymentDate;
    

	public Billing(Long id, Long appointmentId, Double amount, String paymentStatus, LocalDateTime billingDate,
			LocalDateTime paymentDate) {
		super();
		this.id = id;
		this.appointmentId = appointmentId;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
		this.billingDate = billingDate;
		this.paymentDate = paymentDate;
	}


	public Billing() {
		super();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public Long getAppointmentId() {
		return appointmentId;
	}


	public void setAppointmentId(Long appointmentId) {
		this.appointmentId = appointmentId;
	}


	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public String getPaymentStatus() {
		return paymentStatus;
	}


	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}


	public LocalDateTime getBillingDate() {
		return billingDate;
	}


	public void setBillingDate(LocalDateTime billingDate) {
		this.billingDate = billingDate;
	}


	public LocalDateTime getPaymentDate() {
		return paymentDate;
	}


	public void setPaymentDate(LocalDateTime paymentDate) {
		this.paymentDate = paymentDate;
	}


}
