package com.capstone.logicoy.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capstone.logicoy.entity.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long>{
			@Query("""
				    SELECT c.categoryName, SUM(e.amount)
				    FROM Expense e
				    JOIN e.category c
				    WHERE e.user = :userId
				      AND e.createdAt BETWEEN :startDate AND :endDate
				    GROUP BY c.categoryName
				""")
				List<Object[]> getMonthlyExpenseByCategory(
				    @Param("userId") Long userId,
				    @Param("startDate") LocalDate startDate,
				    @Param("endDate") LocalDate endDate
				);


}
