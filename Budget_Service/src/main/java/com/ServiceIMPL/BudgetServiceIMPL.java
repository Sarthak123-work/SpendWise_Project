package com.ServiceIMPL;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DTO.BudgetDTO;
import com.Entity.Budget;
import com.Entity.User;
import com.Exception.UserNotFound;
import com.Repo.BudgetRepository;
import com.Repo.UserRepo;
import com.Service.BudgetService;

@Service
public class BudgetServiceIMPL implements BudgetService{
	
	@Autowired
	private UserRepo ur;
	
	@Autowired
	private ModelMapper mp;
	
	@Autowired
	private BudgetRepository bgr;

	@Override
	public String addBudget(BudgetDTO budgetDTO) {
		User usr=ur.findByEmail(budgetDTO.getUserEmail());
		if(usr==null) {
			throw new UserNotFound("User not found with this email: "+ budgetDTO.getUserEmail());
		}
		
		Budget budget=mp.map(budgetDTO, Budget.class);
		budget.setUser(usr);
		budget.setCurrentSpent(0.0);
	    
	    Budget savedBudget = bgr.save(budget);
		
		return "Budget Added for this mail"+budgetDTO.getUserEmail();
	}

	@Override
	public String updateBudget(Long budgetId, BudgetDTO bgdto) {
		Budget bgt = bgr.findById(budgetId)
	            .orElseThrow(() -> new RuntimeException("Budget not found with id: " + budgetId));

	    bgt.setLimitAmount(bgdto.getLimitAmount());
		bgt.setLimitAmount(bgdto.getLimitAmount());
		bgt.setCategoryType(bgdto.getCategoryType());
		bgt.setStartDate(bgdto.getStartDate());
		bgt.setEndDate(bgdto.getEndDate());
		
		Budget updatedBudget = bgr.save(bgt);
		
		return "Budget Updated with id: "+budgetId;
		
		
	}

	@Override
	public String deleteBudget(Long budgetid) {
		Budget bgt = bgr.findById(budgetid)
	            .orElseThrow(() -> new RuntimeException("Budget not found with id: " + budgetid));
		
		bgr.delete(bgt);
		
		return "Budget Deleted with this id: "+budgetid;
	}

	@Override
	public String getBudgetByid(Long budgetid) {
		if (budgetid == null) {
	        throw new IllegalArgumentException("Budget ID must not be null");
	    }
		Budget bgt = bgr.findById(budgetid)
		        .orElseThrow(() -> new RuntimeException("Budget not found with id: " + budgetid));
		return "Budget with id: "+budgetid+" is "+bgt;
	}

	@Override
	public List<BudgetDTO> getAllBudgets() {
	    List<Budget> budgets = bgr.findAll();
	    List<BudgetDTO> dtoList = new ArrayList<>();

	    for (Budget b : budgets) {
	        BudgetDTO dto = mp.map(b, BudgetDTO.class);

	        // Handle user email manually since ModelMapper can't auto-map nested property
	        if (b.getUser() != null) {
	            dto.setUserEmail(b.getUser().getEmail());
	        }

	        dtoList.add(dto);
	    }

	    return dtoList;
	}

	@Override
	public String getRemBudget(Long budgetid) {
		Budget bgt = bgr.findById(budgetid)
	            .orElseThrow(() -> new RuntimeException("Budget not found with id: " + budgetid));
		
		return "Remaining Budget with id "+budgetid+" is: "+(bgt.getLimitAmount() - bgt.getCurrentSpent());
	}
	
	
	

}
