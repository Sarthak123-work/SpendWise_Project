package com.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.ExpenseDTO;
import com.Entity.Budget;
import com.Entity.Expenses;
import com.Entity.User;
import com.Exception.UserNotFound;
import com.REPO.BudgetRepository;
import com.REPO.ExpenseRepo;
import com.REPO.UserRepo;
import com.Service.ExpenseService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ExpenseServiceImpl implements ExpenseService {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private ExpenseRepo expenseRepo;

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private BudgetRepository bgr;

	@Override
	public String addExpense(ExpenseDTO exdto) {

		User usr = userRepo.findByEmail(exdto.getEmail());

		if (usr == null) {
			throw new UserNotFound("User not fount with this id");
		}

		Expenses expenses = modelMapper.map(exdto, Expenses.class);
		expenses.setUser(usr);

		Expenses savedExpense=expenseRepo.save(expenses);
		
		List<Budget> budgets = bgr.findActiveBudgets(
		        savedExpense.getUser().getUserId(),
		        savedExpense.getCategoryType(),
		        savedExpense.getExpenseDate().toLocalDate()
		);

		for (Budget budget : budgets) {
		    double updatedSpent = budget.getCurrentSpent() + savedExpense.getAmount();
		    budget.setCurrentSpent(updatedSpent);
		    bgr.save(budget);
		}

		log.info("Expense created for user: {}", usr.getEmail());
		return "Expense created successfully for user: " + usr.getEmail();
	}

	@Override
	public List<ExpenseDTO> getAllExpenses() {
		List<Expenses> expenses = expenseRepo.findAll();
		List<ExpenseDTO> dtoList = new ArrayList<>();

		for (Expenses exp : expenses) {
			ExpenseDTO dto = modelMapper.map(exp, ExpenseDTO.class);
			dtoList.add(dto);
		}

		return dtoList;

	}

	@Override
	public ExpenseDTO getById(Long id) {
		Expenses expense = expenseRepo.findById(id)
		        .orElseThrow(() -> new UserNotFound("Expense not found with id: " + id));
		ExpenseDTO dto=modelMapper.map(expense,ExpenseDTO.class);
		return dto;
	}

	@Override
	public String deleteById(Long id) {
		Expenses expense = expenseRepo.findById(id)
		        .orElseThrow(() -> new UserNotFound("Expense not found with id: " + id));
		expenseRepo.deleteById(id);
		return "Expense Deleted by this "+id+" id";
	}

}
