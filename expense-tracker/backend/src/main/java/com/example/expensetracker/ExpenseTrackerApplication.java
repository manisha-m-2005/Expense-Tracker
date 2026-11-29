package com.example.expensetracker;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class ExpenseTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExpenseTrackerApplication.class, args);
    }

    // Inserts 5 sample expenses ONLY when the table is empty and
    // app.load-sample-data=true in application.properties.
    @Bean
    CommandLineRunner loadSampleData(ExpenseRepository repository,
                                     @Value("${app.load-sample-data:true}") boolean loadSample) {
        return args -> {
            if (loadSample && repository.count() == 0) {
                LocalDate today = LocalDate.now();
                repository.save(new Expense("Lunch", "Food", new BigDecimal("200"), today));
                repository.save(new Expense("Bus Fare", "Transport", new BigDecimal("50"), today));
                repository.save(new Expense("Movie Ticket", "Entertainment", new BigDecimal("300"), today));
                repository.save(new Expense("Groceries", "Shopping", new BigDecimal("450"), today));
                repository.save(new Expense("Snacks", "Food", new BigDecimal("80"), today));
            }
        };
    }
}
