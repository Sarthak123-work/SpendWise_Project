package com.REPO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Entity.Budget;
import com.Entity.User;
import com.Enums.CategoryType;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long>{
	List<Budget> findByUser(User user);
	
	@Query("SELECT b FROM Budget b WHERE b.user.userId = :userId " +
		       "AND b.categoryType = :categoryType " +
		       "AND :expenseDate BETWEEN b.startDate AND b.endDate")
		List<Budget> findActiveBudgets(
		        @Param("userId") Integer userId,
		        @Param("categoryType") CategoryType categoryType,
		        @Param("expenseDate") LocalDate expenseDate
		);
}
