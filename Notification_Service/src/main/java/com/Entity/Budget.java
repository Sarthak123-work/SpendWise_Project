package com.Entity;

import java.time.LocalDate;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.Enums.CategoryType;

@Entity
public class Budget {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long budgetId;

    private Double limitAmount;
    private Double currentSpent;
    private LocalDate startDate;
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private CategoryType categoryType;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    
    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "budget_id")
    private java.util.List<Expenses> expensesList;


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


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public java.util.List<Expenses> getExpensesList() {
		return expensesList;
	}


	public void setExpensesList(java.util.List<Expenses> expensesList) {
		this.expensesList = expensesList;
	}


	public Budget(Long budgetId, Double limitAmount, Double currentSpent, LocalDate startDate, LocalDate endDate,
			CategoryType categoryType, User user, List<Expenses> expensesList) {
		super();
		this.budgetId = budgetId;
		this.limitAmount = limitAmount;
		this.currentSpent = currentSpent;
		this.startDate = startDate;
		this.endDate = endDate;
		this.categoryType = categoryType;
		this.user = user;
		this.expensesList = expensesList;
	}


	public Budget() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "Budget [budgetId=" + budgetId + ", limitAmount=" + limitAmount + ", currentSpent=" + currentSpent
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", categoryType=" + categoryType + ", user="
				+ user + ", expensesList=" + expensesList + "]";
	}
    
    

}
