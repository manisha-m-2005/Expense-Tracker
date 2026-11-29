package com.example.expensetracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

// This class maps to the "expenses" table in MySQL.
@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
    private Long id;

    @NotBlank(message = "Please enter expense name.")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Please select a category.")
    @Column(nullable = false)
    private String category;

    @NotNull(message = "Please enter the amount.")
    @Positive(message = "Amount must be greater than 0.")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @NotNull(message = "Please select a date.")
    @Column(nullable = false)
    private LocalDate date;

    // Empty constructor is required by JPA
    public Expense() {
    }

    public Expense(String name, String category, BigDecimal amount, LocalDate date) {
        this.name = name;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
