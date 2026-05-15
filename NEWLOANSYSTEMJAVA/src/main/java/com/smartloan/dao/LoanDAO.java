package com.smartloan.dao;

import com.smartloan.model.Loan;
import java.util.List;
import java.util.Optional;

/**
 * LoanDAO - Data Access Object interface for Loan operations
 * Implements DAO pattern
 */
public interface LoanDAO {
    boolean save(Loan loan);
    boolean update(Loan loan);
    boolean delete(int loanId);
    Optional<Loan> findById(int loanId);
    List<Loan> findAll();
    List<Loan> findByBorrowerId(int borrowerId);
    List<Loan> findByStatus(String status);
    List<Loan> findByLoanType(String loanType);
    double getTotalLoanAmount();
    double getTotalActiveLoans();
}
