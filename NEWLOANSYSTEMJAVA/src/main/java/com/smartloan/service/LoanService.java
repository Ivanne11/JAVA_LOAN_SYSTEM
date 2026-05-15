package com.smartloan.service;

import com.smartloan.dao.LoanDAO;
import com.smartloan.dao.LoanDAOImpl;
import com.smartloan.model.Loan;
import com.smartloan.model.PersonalLoan;
import com.smartloan.model.BusinessLoan;
import com.smartloan.model.HomeLoan;
import com.smartloan.util.LoanCalculator;
import com.smartloan.util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * LoanService - Business logic layer for Loan operations
 * Implements loan processing and early payment recalculation
 */
public class LoanService {
    private final LoanDAO loanDAO;

    public LoanService() {
        this.loanDAO = new LoanDAOImpl();
    }

    public LoanService(LoanDAO loanDAO) {
        this.loanDAO = loanDAO;
    }

    public boolean createLoan(int borrowerId, String loanType, double principalAmount, 
                              double interestRate, int termMonths, LocalDate startDate) {
        if (!InputValidator.isValidPositiveNumber(String.valueOf(principalAmount))) {
            throw new IllegalArgumentException("Invalid principal amount");
        }
        if (!InputValidator.isValidPositiveNumber(String.valueOf(interestRate))) {
            throw new IllegalArgumentException("Invalid interest rate");
        }
        if (!InputValidator.isValidLoanTerm(String.valueOf(termMonths))) {
            throw new IllegalArgumentException("Invalid loan term");
        }

        Loan loan = createLoanByType(loanType, borrowerId, principalAmount, interestRate, termMonths, startDate);
        
        if (!loan.isEligibleForLoan()) {
            throw new IllegalArgumentException("Loan does not meet eligibility criteria");
        }

        return loanDAO.save(loan);
    }

    private Loan createLoanByType(String loanType, int borrowerId, double principalAmount, 
                                   double interestRate, int termMonths, LocalDate startDate) {
        switch (loanType) {
            case "Personal Loan":
                return new PersonalLoan(borrowerId, principalAmount, interestRate, termMonths, startDate);
            case "Business Loan":
                return new BusinessLoan(borrowerId, principalAmount, interestRate, termMonths, startDate);
            case "Home Loan":
                return new HomeLoan(borrowerId, principalAmount, interestRate, termMonths, startDate);
            default:
                throw new IllegalArgumentException("Invalid loan type");
        }
    }

    public boolean updateLoan(Loan loan) {
        return loanDAO.update(loan);
    }

    public boolean deleteLoan(int loanId) {
        return loanDAO.delete(loanId);
    }

    public Optional<Loan> getLoanById(int loanId) {
        return loanDAO.findById(loanId);
    }

    public List<Loan> getAllLoans() {
        return loanDAO.findAll();
    }

    public List<Loan> getLoansByBorrowerId(int borrowerId) {
        return loanDAO.findByBorrowerId(borrowerId);
    }

    public List<Loan> getLoansByStatus(String status) {
        return loanDAO.findByStatus(status);
    }

    public List<Loan> getLoansByType(String loanType) {
        return loanDAO.findByLoanType(loanType);
    }

    /**
     * Process early payment and recalculate loan
     */
    public boolean processEarlyPayment(int loanId, double earlyPaymentAmount) {
        Optional<Loan> loanOpt = loanDAO.findById(loanId);
        if (loanOpt.isPresent()) {
            Loan loan = loanOpt.get();
            loan.processEarlyPayment(earlyPaymentAmount);
            return loanDAO.update(loan);
        }
        return false;
    }

    /**
     * Calculate monthly payment for a loan
     */
    public double calculateMonthlyPayment(double principal, double rate, int months) {
        return LoanCalculator.calculateMonthlyPayment(principal, rate, months);
    }

    /**
     * Calculate total interest for a loan
     */
    public double calculateTotalInterest(double principal, double rate, int months) {
        return LoanCalculator.calculateTotalInterest(principal, rate, months);
    }

    /**
     * Calculate interest saved by early payment
     */
    public double calculateInterestSaved(int loanId, double earlyPaymentAmount) {
        Optional<Loan> loanOpt = loanDAO.findById(loanId);
        if (loanOpt.isPresent()) {
            Loan loan = loanOpt.get();
            LocalDate now = LocalDate.now();
            long remainingMonths = java.time.temporal.ChronoUnit.MONTHS.between(now, loan.getEndDate());
            if (remainingMonths > 0) {
                return LoanCalculator.calculateInterestSaved(
                        loan.getPrincipalAmount(), 
                        loan.getInterestRate(), 
                        (int) remainingMonths, 
                        earlyPaymentAmount
                );
            }
        }
        return 0.0;
    }

    /**
     * Get total loan amount across all loans
     */
    public double getTotalLoanAmount() {
        return loanDAO.getTotalLoanAmount();
    }

    /**
     * Get total active loans amount
     */
    public double getTotalActiveLoans() {
        return loanDAO.getTotalActiveLoans();
    }

    /**
     * Update loan status
     */
    public boolean updateLoanStatus(int loanId, String newStatus) {
        Optional<Loan> loanOpt = loanDAO.findById(loanId);
        if (loanOpt.isPresent()) {
            Loan loan = loanOpt.get();
            loan.setStatus(newStatus);
            return loanDAO.update(loan);
        }
        return false;
    }
}
