package com.smartloan.dao;

import com.smartloan.model.Transaction;
import java.util.List;
import java.util.Optional;

/**
 * TransactionDAO - Data Access Object interface for Transaction operations
 * Implements DAO pattern
 */
public interface TransactionDAO {
    boolean save(Transaction transaction);
    boolean update(Transaction transaction);
    boolean delete(int transactionId);
    Optional<Transaction> findById(int transactionId);
    List<Transaction> findAll();
    List<Transaction> findByLoanId(int loanId);
    List<Transaction> findByType(String transactionType);
    double getTotalPaymentsByLoanId(int loanId);
    double getTotalRevenue();
}
