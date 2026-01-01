package com.Repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Entity.Budget;
import com.Enums.CategoryType;

@Repository
public interface BudgetRepo extends JpaRepository<Budget, Long> {

    @Query("SELECT b FROM Budget b WHERE b.currentSpent >= b.limitAmount")
    List<Budget> findExceededBudgets();

    @Query("SELECT b FROM Budget b WHERE b.endDate = :date")
    List<Budget> findBudgetsEndingOn(LocalDate date);
}
