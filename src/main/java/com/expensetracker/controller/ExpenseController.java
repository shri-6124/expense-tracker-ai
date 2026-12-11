package com.expensetracker.controller;

import com.expensetracker.dto.CategorySummaryResponse;
import com.expensetracker.dto.ExpenseDraftResponse;
import com.expensetracker.dto.ReceiptExtractRequest;
import com.expensetracker.entity.Expense;
import com.expensetracker.entity.ExpenseCategory;
import com.expensetracker.service.ExpenseService;
import com.expensetracker.service.ReceiptExtractionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final ReceiptExtractionService receiptExtractionService;

    public ExpenseController(ExpenseService expenseService, ReceiptExtractionService receiptExtractionService) {
        this.expenseService = expenseService;
        this.receiptExtractionService = receiptExtractionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense createExpense(@Valid @RequestBody Expense expense) {
        return expenseService.createExpense(expense);
    }

    @GetMapping
    public List<Expense> getAllExpenses(
            @RequestParam(required = false) ExpenseCategory category,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return expenseService.getAllExpenses(category, startDate, endDate);
    }

    @GetMapping("/summary")
    public List<CategorySummaryResponse> getCategorySummary(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return expenseService.getCategorySummary(startDate, endDate);
    }

    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return expenseService.getExpenseById(id);
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @Valid @RequestBody Expense expense) {
        return expenseService.updateExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }

    @PostMapping("/extract")
    public ExpenseDraftResponse extractExpenseDraft(@Valid @RequestBody ReceiptExtractRequest request) {
        return receiptExtractionService.extractFromNote(request.getText());
    }
}