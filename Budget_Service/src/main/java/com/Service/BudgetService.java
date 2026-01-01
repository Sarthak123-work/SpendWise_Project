package com.Service;

import java.util.List;

import com.DTO.BudgetDTO;
import com.Entity.Budget;

public interface BudgetService {

	String addBudget(BudgetDTO budgetDTO);

	String updateBudget(Long budgetId , BudgetDTO bgdto);

	String deleteBudget(Long budgetid);

	String getBudgetByid(Long budgetid);

	List<BudgetDTO> getAllBudgets();

	String getRemBudget(Long budgetid);
	
	

}
