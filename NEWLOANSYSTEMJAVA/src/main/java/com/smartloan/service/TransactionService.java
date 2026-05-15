package com.smartloan.service;

import com.smartloan.dao.TransactionDAO;
import com.smartloan.dao.TransactionDAOImpl;
import com.smartloan.model.Transaction;
import com.smartloan.util.InputValidator;

import java.util.List;
import java.util.Optional;

/**
 * TransactionService - Business logic layer for Transaction operations
 */
public class TransactionService {
    private final TransactionDAO transactionDAO;

    public TransactionService() {
        this.transactionDAO = new TransactionDAOImpl();
    }

    public TransactionService(TransactionDAO transactionDAO) {
        this.transactionDAO = transactionDAO;
    }

    public boolean createTransaction(int loanId, String transactionType, double amount, String description) {
        if (!InputValidator.isValidPositiveNumber(String.valueOf(amount))) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        Transaction transaction = new Transaction(loanId, transactionType, amount, description);
        return transactionDAO.save(transaction);
    }

    public boolean updateTransaction(Transaction transaction) {
        return transactionDAO.update(transaction);
    }

    public boolean deleteTransaction(int transactionId) {
        return transactionDAO.delete(transactionId);
    }

    public Optional<Transaction> getTransactionById(int transactionId) {
        return transactionDAO.findById(transactionId);
    }

    public List<Transaction> getAllTransactions() {
        return transactionDAO.findAll();
    }

    public List<Transaction> getTransactionsByLoanId(int loanId) {
        return transactionDAO.findByLoanId(loanId);
    }

    public List<Transaction> getTransactionsByType(String transactionType) {
        return transactionDAO.findByType(transactionType);
    }

    /**
     * Get total payments for a specific loan
     */
    public double getTotalPaymentsByLoanId(int loanId) {
        return transactionDAO.getTotalPaymentsByLoanId(loanId);
    }

    /**
     * Get total revenue across all transactions
     */
    public double getTotalRevenue() {
        return transactionDAO.getTotalRevenue();
    }

    /**
     * Record a payment transaction
     */
    public boolean recordPayment(int loanId, double amount, String description) {
        return createTransaction(loanId, "Payment", amount, description);
    }

    /**
     * Record an early payment transaction
     */
    public boolean recordEarlyPayment(int loanId, double amount, String description) {
        return createTransaction(loanId, "Early Payment", amount, description);
    }

    /**
     * Record a late fee transaction
     */
    public boolean recordLateFee(int loanId, double amount, String description) {
        return createTransaction(loanId, "Late Fee", amount, description);
    }
}
