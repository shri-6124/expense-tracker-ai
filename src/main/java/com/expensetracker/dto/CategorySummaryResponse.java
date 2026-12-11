package com.expensetracker.dto;

import com.expensetracker.entity.ExpenseCategory;
import java.math.BigDecimal;

public class CategorySummaryResponse {

    private ExpenseCategory category;
    private BigDecimal totalAmount;
    private long transactionCount;

    public CategorySummaryResponse(ExpenseCategory category, BigDecimal totalAmount, long transactionCount) {
        this.category = category;
        this.totalAmount = totalAmount != null ? totalAmount : BigDecimal.ZERO;
        this.transactionCount = transactionCount;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public long getTransactionCount() {
        return transactionCount;
    }
}