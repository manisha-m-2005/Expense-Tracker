package com.example.expensetracker.controller;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // GET /api/expenses -> list all expenses
    @GetMapping
    public List<Expense> getAll() {
        return service.getAllExpenses();
    }

    // GET /api/expenses/total -> {"total": 1080.00}
    @GetMapping("/total")
    public Map<String, BigDecimal> getTotal() {
        return Map.of("total", service.getTotal());
    }

    // POST /api/expenses -> add expense (returns 201 Created)
    @PostMapping
    public ResponseEntity<Expense> add(@Valid @RequestBody Expense expense) {
        Expense saved = service.addExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // DELETE /api/expenses/{id} -> 204 if deleted, 404 if not found
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        if (service.deleteExpense(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Expense not found with id " + id));
    }
}
