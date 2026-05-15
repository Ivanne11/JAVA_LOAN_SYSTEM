package com.smartloan.model;

/**
 * ILoanProcessor - Interface for loan processing operations
 * Implements Abstraction OOP principle
 */
public interface ILoanProcessor {
    double calculateMonthlyPayment();
    double calculateTotalInterest();
    boolean isEligibleForLoan();
    void processEarlyPayment(double amount);
}
