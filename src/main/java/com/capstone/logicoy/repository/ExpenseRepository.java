package com.capstone.logicoy.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.capstone.logicoy.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{
	@Query("""
			SELECT c.categoryName, SUM(e.amount)
			FROM Expense e
			JOIN e.category c
			WHERE e.user.id = :userId
			AND e.createdAt BETWEEN :start AND :end
			GROUP BY c.categoryName
			""")
			List<Object[]> getMonthlyExpenseByCategory(
			    Long userId,
			    LocalDate start,
			    LocalDate end
			);

}
