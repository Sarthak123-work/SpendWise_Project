package com.Service;

import java.util.List;

import com.DTO.ExpenseDTO;

public interface ExpenseService {

	public String addExpense(ExpenseDTO exdto);

	public List<ExpenseDTO> getAllExpenses();

	public ExpenseDTO getById(Long id);

	public String deleteById(Long id);
}
