package com.expensetracker.service;

import com.expensetracker.dto.CategorySummaryResponse;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.ExpenseCategory;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Expense createExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses(ExpenseCategory category, LocalDate startDate, LocalDate endDate) {
        return expenseRepository.findFiltered(category, startDate, endDate);
    }

    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
    }

    public Expense updateExpense(Long id, Expense updatedDetails) {
        Expense existing = getExpenseById(id);
        existing.setMerchant(updatedDetails.getMerchant());
        existing.setAmount(updatedDetails.getAmount());
        existing.setCurrency(updatedDetails.getCurrency());
        existing.setCategory(updatedDetails.getCategory());
        existing.setExpenseDate(updatedDetails.getExpenseDate());
        existing.setRawNote(updatedDetails.getRawNote());
        existing.setWasAiAssisted(updatedDetails.isWasAiAssisted());
        return expenseRepository.save(existing);
    }

    public void deleteExpense(Long id) {
        Expense existing = getExpenseById(id);
        expenseRepository.delete(existing);
    }

    public List<CategorySummaryResponse> getCategorySummary(LocalDate startDate, LocalDate endDate) {
        return expenseRepository.summarizeByCategory(startDate, endDate);
    }
}