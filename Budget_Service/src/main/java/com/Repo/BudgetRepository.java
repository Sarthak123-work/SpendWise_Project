package com.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Budget;
import com.Entity.User;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long>{
	List<Budget> findByUser(User user);
}
