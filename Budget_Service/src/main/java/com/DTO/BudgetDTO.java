package com.DTO;

import java.time.LocalDate;

import com.Enums.CategoryType;

public class BudgetDTO {
	
	private Long budgetId;

    
    private Double limitAmount;
    private Double currentSpent;
    private LocalDate startDate;
    private LocalDate endDate;
    
    private CategoryType categoryType;

    private String userEmail;

	public Long getBudgetId() {
		return budgetId;
	}

	public void setBudgetId(Long budgetId) {
		this.budgetId = budgetId;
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

	public CategoryType getCategoryType() {
		return categoryType;
	}

	public void setCategoryType(CategoryType categoryType) {
		this.categoryType = categoryType;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public BudgetDTO(Long budgetId, Double limitAmount, Double currentSpent, LocalDate startDate, LocalDate endDate,
			CategoryType categoryType, String userEmail) {
		super();
		this.budgetId = budgetId;
		this.limitAmount = limitAmount;
		this.currentSpent = currentSpent;
		this.startDate = startDate;
		this.endDate = endDate;
		this.categoryType = categoryType;
		this.userEmail = userEmail;
	}

	public BudgetDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "BudgetDTO [budgetId=" + budgetId + ", limitAmount=" + limitAmount + ", currentSpent=" + currentSpent
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", categoryType=" + categoryType
				+ ", userEmail=" + userEmail + "]";
	}
    
    


}
