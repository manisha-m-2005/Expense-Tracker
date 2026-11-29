package com.example.expensetracker.service;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<Expense> getAllExpenses() {
        return repository.findAllByOrderByDateDescIdDesc();
    }

    public Expense addExpense(Expense expense) {
        expense.setId(null); // make sure a NEW row is always created
        expense.setName(expense.getName().trim());
        return repository.save(expense);
    }

    // Returns true if deleted, false if the id does not exist
    public boolean deleteExpense(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    public BigDecimal getTotal() {
        return repository.getTotalAmount();
    }
}
