package com.Entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.Enums.CategoryType;

@Entity
public class Expenses {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	private String email;

    private Double amount;
    
    @Enumerated(EnumType.STRING)
    private CategoryType categoryType;


    private String description;

    private LocalDateTime expenseDate;
    
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getAmount() {
		return amount;
	}


	public void setAmount(Double amount) {
		this.amount = amount;
	}


	public CategoryType getCategoryType() {
		return categoryType;
	}


	public void setCategoryType(CategoryType categoryType) {
		this.categoryType = categoryType;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public LocalDateTime getExpenseDate() {
		return expenseDate;
	}


	public void setExpenseDate(LocalDateTime expenseDate) {
		this.expenseDate = expenseDate;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public Expenses(Long id, Double amount, CategoryType categoryType, String description, LocalDateTime expenseDate,
			User user) {
		super();
		this.id = id;
		this.amount = amount;
		this.categoryType = categoryType;
		this.description = description;
		this.expenseDate = expenseDate;
		this.user = user;
	}


	@Override
	public String toString() {
		return "Expenses [id=" + id + ", amount=" + amount + ", categoryType=" + categoryType + ", description="
				+ description + ", expenseDate=" + expenseDate + ", user=" + user + "]";
	}


	public Expenses() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

    
    


}