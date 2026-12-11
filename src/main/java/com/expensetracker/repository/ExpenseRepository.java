package com.expensetracker.repository;

import com.expensetracker.dto.CategorySummaryResponse;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("""
            SELECT e FROM Expense e
            WHERE (:category IS NULL OR e.category = :category)
              AND (:startDate IS NULL OR e.expenseDate >= :startDate)
              AND (:endDate IS NULL OR e.expenseDate <= :endDate)
            ORDER BY e.expenseDate DESC, e.id DESC
            """)
    List<Expense> findFiltered(
            @Param("category") ExpenseCategory category,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("""
            SELECT new com.expensetracker.dto.CategorySummaryResponse(
                e.category,
                SUM(e.amount),
                COUNT(e)
            )
            FROM Expense e
            WHERE (:startDate IS NULL OR e.expenseDate >= :startDate)
              AND (:endDate IS NULL OR e.expenseDate <= :endDate)
            GROUP BY e.category
            ORDER BY SUM(e.amount) DESC
            """)
    List<CategorySummaryResponse> summarizeByCategory(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}