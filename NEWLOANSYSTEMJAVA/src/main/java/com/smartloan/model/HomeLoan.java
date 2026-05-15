package com.smartloan.model;

import java.time.LocalDate;

/**
 * HomeLoan - Specific loan type for home/mortgage loans
 * Implements Inheritance OOP principle from base Loan class
 */
public class HomeLoan extends Loan {
    private static final double MAX_PRINCIPAL = 1000000.00;
    private static final double MIN_INTEREST_RATE = 4.0;
    private static final double MAX_INTEREST_RATE = 12.0;

    public HomeLoan() {
        super("Home Loan");
    }

    public HomeLoan(int borrowerId, double principalAmount, double interestRate, 
                   int termMonths, LocalDate startDate) {
        super(borrowerId, "Home Loan", principalAmount, interestRate, termMonths, startDate);
    }

    @Override
    public boolean isEligibleForLoan() {
        // Home loan specific eligibility criteria
        return super.isEligibleForLoan() 
                && getPrincipalAmount() <= MAX_PRINCIPAL
                && getInterestRate() >= MIN_INTEREST_RATE
                && getInterestRate() <= MAX_INTEREST_RATE;
    }

    @Override
    public void processEarlyPayment(double amount) {
        // Home loans may have specific early payment terms
        if (amount > 0) {
            super.processEarlyPayment(amount);
        }
    }

    public double getMaxPrincipal() {
        return MAX_PRINCIPAL;
    }

    public double getMinInterestRate() {
        return MIN_INTEREST_RATE;
    }

    public double getMaxInterestRate() {
        return MAX_INTEREST_RATE;
    }
}
