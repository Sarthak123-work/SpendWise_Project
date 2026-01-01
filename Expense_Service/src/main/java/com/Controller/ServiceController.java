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

import com.DTO.ExpenseDTO;
import com.Service.ExpenseService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/ExService")
public class ServiceController {
	
	@Autowired
	private ExpenseService exser;
	
	@PostMapping("/addExpense")
	public ResponseEntity<?> addExpense(@RequestBody ExpenseDTO exdto){
		log.info("Adding Expense");
		return new ResponseEntity<>(exser.addExpense(exdto),HttpStatus.CREATED);
	}
	
	@GetMapping("/getAllExpenses")
	public ResponseEntity<?> getAllExpenses(){
		log.info("Getting All Expenses");
		return new ResponseEntity<>(exser.getAllExpenses(),HttpStatus.OK);
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id){
		log.info("Getting by id");
		return new ResponseEntity<>(exser.getById(id),HttpStatus.FOUND);
				
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id){
		log.info("Deleting by id");
		return new ResponseEntity<>(exser.deleteById(id),HttpStatus.OK);
				
	}

}
