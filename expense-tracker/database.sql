-- Run this once in MySQL Workbench / MySQL Command Line
CREATE DATABASE IF NOT EXISTS expense_tracker;

-- Optional: the backend creates this table automatically, so you can skip the part below.
USE expense_tracker;
CREATE TABLE IF NOT EXISTS expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    date DATE NOT NULL
);
