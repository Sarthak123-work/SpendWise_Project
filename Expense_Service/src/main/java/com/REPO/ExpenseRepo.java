package com.REPO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Expenses;

@Repository
public interface ExpenseRepo extends JpaRepository<Expenses, Long>{
	
	List<Expenses> findUserById(Long id);

}
