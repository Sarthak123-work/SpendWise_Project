package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.BudgetDTO;
import com.Service.BudgetService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/BudgetService")
public class BudgetController {
	
	@Autowired
	private BudgetService bs;
	
	@PostMapping("/addBudget")
	public ResponseEntity<?> addBudget(@RequestBody BudgetDTO budgetDTO){
		log.info("Adding new budget for user: {}", budgetDTO.getUserEmail());
		return new ResponseEntity<>(bs.addBudget(budgetDTO) , HttpStatus.CREATED);
	}
	
	
	@PostMapping("/updateBudget/{id}")
	public ResponseEntity<?> updateBudget(@PathVariable Long id,@RequestBody BudgetDTO bgtDTO){
		log.info("Updating existing budget for user: {}", bgtDTO.getUserEmail());
		return new ResponseEntity<>(bs.updateBudget(id, bgtDTO), HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteBudget/{id}")
	public ResponseEntity<?> deleteBudget(@PathVariable Long id){
		log.info("Deleting Budget with this id: "+id);
		return new ResponseEntity<>(bs.deleteBudget(id),HttpStatus.OK);
	}
	
	@GetMapping("getBudgetByid/{id}")
	public ResponseEntity<?> getBudgetByid(@PathVariable Long id){
		log.info("Getting Budget with this id"+id);
		return new ResponseEntity<>(bs.getBudgetByid(id),HttpStatus.CREATED);
	}
	
	@GetMapping("getAllBudgets")
	public ResponseEntity<?> getAllBudgets(){
		log.info("Getting All Budgets");
		return new ResponseEntity<>(bs.getAllBudgets(),HttpStatus.OK);
	}
	
	@GetMapping("getRemainingBudget/{id}")
	public ResponseEntity<?> getRemBudget(@PathVariable Long id){
		log.info("Getting Remaining Budget with id: "+id);
		return new ResponseEntity<>(bs.getRemBudget(id),HttpStatus.OK);
	}

}
