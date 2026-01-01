package com.DTO;

import java.time.LocalDate;

public class NotificationDTO {

    private String email;
    private String categoryType;
    private Double limitAmount;
    private Double currentSpent;
    private LocalDate endDate;
    private Double remainingAmount;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCategoryType() {
		return categoryType;
	}
	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}
	public Double getLimitAmount() {
		return limitAmount;
	}
	public void setLimitAmount(Double limitAmount) {
		this.limitAmount = limitAmount;
	}
	public Double getCurrentSpent() {
		return currentSpent;
	}
	public void setCurrentSpent(Double currentSpent) {
		this.currentSpent = currentSpent;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Double getRemainingAmount() {
		return remainingAmount;
	}
	public void setRemainingAmount(Double remainingAmount) {
		this.remainingAmount = remainingAmount;
	}
	@Override
	public String toString() {
		return "NotificationDTO [email=" + email + ", categoryType=" + categoryType + ", limitAmount=" + limitAmount
				+ ", currentSpent=" + currentSpent + ", endDate=" + endDate + ", remainingAmount=" + remainingAmount
				+ "]";
	}
	public NotificationDTO(String email, String categoryType, Double limitAmount, Double currentSpent,
			LocalDate endDate, Double remainingAmount) {
		super();
		this.email = email;
		this.categoryType = categoryType;
		this.limitAmount = limitAmount;
		this.currentSpent = currentSpent;
		this.endDate = endDate;
		this.remainingAmount = remainingAmount;
	}
	public NotificationDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    // getters & setters
    
    
	
}
