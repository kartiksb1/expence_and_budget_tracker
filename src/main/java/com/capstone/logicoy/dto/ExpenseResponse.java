package com.capstone.logicoy.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.capstone.logicoy.entity.Category;
import com.capstone.logicoy.entity.Expense;

public class ExpenseResponse {
    private Long id;
    private String discription;
    private BigDecimal amount;
    private LocalDateTime date;

    // Constructor
    public ExpenseResponse(Expense expense) {
        this.id = expense.getId();
        this.discription = expense.getDescription();
        this.amount = expense.getAmount();
        this.date = expense.getCreatedAt();
    }

    // Getters and setters
    public Long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
    public void setId(Long id) { this.id = id; }
    
    
    public String getDiscription() {return discription; }
	public void setDiscription(String discription) {this.discription = discription;}
	public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
