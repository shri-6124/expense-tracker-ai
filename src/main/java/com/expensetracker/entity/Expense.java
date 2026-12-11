package com.expensetracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expense {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Merchant is required")
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private 	String merchant;
	
	@NotNull(message = "Amount is required")
	@DecimalMin(value = "0.01",message = "Amount must be greater 	than zero")
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal amount;
	
	@NotBlank
	@Column(nullable = false, length = 10)
	private String currency = "INR";
	
	@NotNull(message = "Category is required")
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 40)
	private ExpenseCategory category;
	
	@NotNull(message = "Expense date is required")
	@Column(name = "expense_date", nullable = false)
	private LocalDate expenseDate;
	
	@Size(max = 500)
	@Column(name = "raw_note", length = 500)
	private String rawNote;
	
	@Column(name = "was_ai_assisted", nullable = false)
	private boolean wasAiAssisted = false;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt = LocalDateTime.now();
	
	public Expense() {}
	
	public Long getId() {return id;}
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
    public LocalDateTime getCreatedAt() { return createdAt; }
}
