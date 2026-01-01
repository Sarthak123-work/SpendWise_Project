package com.DTO;

import java.time.LocalDateTime;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.Enums.CategoryType;

public class ExpenseDTO {
	
		private String email;
	
	 	private Double amount;
	    
	    @Enumerated(EnumType.STRING)
	    private CategoryType categoryType;


	    private String description;

	    private LocalDateTime expenseDate;
	    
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
		
		public ExpenseDTO(Double amount, CategoryType categoryType, String description, LocalDateTime expenseDate) {
			super();
			this.amount = amount;
			this.categoryType = categoryType;
			this.description = description;
			this.expenseDate = expenseDate;
			
		}


		@Override
		public String toString() {
			return "ExpenseDTO [amount=" + amount + ", categoryType=" + categoryType + ", description=" + description
					+ ", expenseDate=" + expenseDate + "]";
		}


		public ExpenseDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
		

}
