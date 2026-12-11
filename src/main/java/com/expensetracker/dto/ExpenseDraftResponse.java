package com.expensetracker.dto;

import com.expensetracker.entity.ExpenseCategory;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseDraftResponse {

    private String merchant;
    private BigDecimal amount;
    private String currency;
    private ExpenseCategory category;
    private LocalDate expenseDate;
    private String rawNote;
    private boolean wasAiAssisted;
    private String message;

    public String getMerchant() { return merchant; }
    public void setMerchant(String merchant) { this.merchant = merchant; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public ExpenseCategory getCategory() { return category; }
    public void setCategory(ExpenseCategory category) { this.category = category; }
    public LocalDate getExpenseDate() { return expenseDate; }
    public void setExpenseDate(LocalDate expenseDate) { this.expenseDate = expenseDate; }
    public String getRawNote() { return rawNote; }
    public void setRawNote(String rawNote) { this.rawNote = rawNote; }
    public boolean isWasAiAssisted() { return wasAiAssisted; }
    public void setWasAiAssisted(boolean wasAiAssisted) { this.wasAiAssisted = wasAiAssisted; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}