-- ============================================
-- Smart Loan Management System Database Schema
-- ============================================

-- Drop existing tables if they exist
DROP TABLE IF EXISTS transactions;
DROP TABLE IF EXISTS loans;
DROP TABLE IF EXISTS borrowers;
DROP TABLE IF EXISTS users;

-- ============================================
-- DDL: Table Definitions
-- ============================================

-- Users Table (for authentication)
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Borrowers Table (encrypted sensitive data)
CREATE TABLE borrowers (
    borrower_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone_encrypted TEXT NOT NULL,
    address_encrypted TEXT NOT NULL,
    credit_score INT DEFAULT 70,
    risk_level VARCHAR(20) DEFAULT 'Medium',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Loans Table
CREATE TABLE loans (
    loan_id INT PRIMARY KEY AUTO_INCREMENT,
    borrower_id INT NOT NULL,
    loan_type VARCHAR(50) NOT NULL,
    principal_amount DECIMAL(15, 2) NOT NULL,
    interest_rate DECIMAL(5, 2) NOT NULL,
    term_months INT NOT NULL,
    monthly_payment DECIMAL(15, 2) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (borrower_id) REFERENCES borrowers(borrower_id)
);

-- Transactions Table
CREATE TABLE transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    loan_id INT NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description TEXT,
    FOREIGN KEY (loan_id) REFERENCES loans(loan_id)
);

-- ============================================
-- DML: Dummy Data Seed
-- ============================================

-- Insert Users (password is 'admin123' hashed with BCrypt)
INSERT INTO users (username, password_hash, role) VALUES
('admin', '$2a$12$tl5pBVHQMURyXA/oLn72je3ft9lbOYkZwVeeM9X0qiP0OwQNXjY1m', 'Admin'),
('manager', '$2a$12$tl5pBVHQMURyXA/oLn72je3ft9lbOYkZwVeeM9X0qiP0OwQNXjY1m', 'Manager'),
('officer', '$2a$12$tl5pBVHQMURyXA/oLn72je3ft9lbOYkZwVeeM9X0qiP0OwQNXjY1m', 'Officer');

-- Insert Borrowers (phone and address are AES-256 encrypted placeholders)
-- In production, these would be encrypted using AES-256
INSERT INTO borrowers (first_name, last_name, email, phone_encrypted, address_encrypted, credit_score, risk_level) VALUES
('John', 'Smith', 'john.smith@email.com', 'U2FsdGVkX1+encrypted_phone_1', 'U2FsdGVkX1+encrypted_address_1', 85, 'Low'),
('Jane', 'Doe', 'jane.doe@email.com', 'U2FsdGVkX1+encrypted_phone_2', 'U2FsdGVkX1+encrypted_address_2', 72, 'Low'),
('Michael', 'Johnson', 'michael.j@email.com', 'U2FsdGVkX1+encrypted_phone_3', 'U2FsdGVkX1+encrypted_address_3', 55, 'Medium'),
('Sarah', 'Williams', 'sarah.w@email.com', 'U2FsdGVkX1+encrypted_phone_4', 'U2FsdGVkX1+encrypted_address_4', 45, 'High'),
('David', 'Brown', 'david.brown@email.com', 'U2FsdGVkX1+encrypted_phone_5', 'U2FsdGVkX1+encrypted_address_5', 90, 'Low');

-- Insert Loans (3 loan types: Personal, Business, Home)
INSERT INTO loans (borrower_id, loan_type, principal_amount, interest_rate, term_months, monthly_payment, start_date, end_date, status) VALUES
(1, 'Personal Loan', 15000.00, 8.5, 36, 474.00, '2024-01-15', '2027-01-15', 'Active'),
(2, 'Business Loan', 50000.00, 10.0, 60, 1062.00, '2024-02-01', '2029-02-01', 'Active'),
(3, 'Home Loan', 200000.00, 7.5, 360, 1398.00, '2024-03-01', '2054-03-01', 'Active'),
(4, 'Personal Loan', 25000.00, 9.0, 48, 621.00, '2024-04-10', '2028-04-10', 'Active'),
(5, 'Business Loan', 75000.00, 11.0, 72, 1456.00, '2024-05-15', '2030-05-15', 'Active');

-- Insert Transactions (10 sample transactions)
INSERT INTO transactions (loan_id, transaction_type, amount, description) VALUES
(1, 'Payment', 474.00, 'Monthly payment - January 2024'),
(1, 'Payment', 474.00, 'Monthly payment - February 2024'),
(2, 'Payment', 1062.00, 'Monthly payment - February 2024'),
(2, 'Payment', 1062.00, 'Monthly payment - March 2024'),
(3, 'Payment', 1398.00, 'Monthly payment - March 2024'),
(3, 'Payment', 1398.00, 'Monthly payment - April 2024'),
(4, 'Payment', 621.00, 'Monthly payment - April 2024'),
(4, 'Early Payment', 2000.00, 'Additional principal payment'),
(5, 'Payment', 1456.00, 'Monthly payment - May 2024'),
(1, 'Late Fee', 25.00, 'Late payment fee');

-- ============================================
-- Indexes for Performance
-- ============================================

CREATE INDEX idx_borrowers_email ON borrowers(email);
CREATE INDEX idx_loans_borrower_id ON loans(borrower_id);
CREATE INDEX idx_loans_status ON loans(status);
CREATE INDEX idx_transactions_loan_id ON transactions(loan_id);
CREATE INDEX idx_transactions_date ON transactions(transaction_date);
