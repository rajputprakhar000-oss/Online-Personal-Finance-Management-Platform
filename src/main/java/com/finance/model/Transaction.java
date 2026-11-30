package com.finance.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private int transactionId;
    private int userId;
    private String type;
    private String category;
    private BigDecimal amount;
    private LocalDate date;
    private String description;

    public Transaction(int userId, String type, String category,
                       BigDecimal amount, LocalDate date, String description) {
        this.userId = userId;
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public int getTransactionId() { return transactionId; }
    public int getUserId() { return userId; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
}
