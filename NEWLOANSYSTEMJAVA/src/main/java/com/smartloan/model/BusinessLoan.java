package com.smartloan.model;

import java.time.LocalDate;

/**
 * BusinessLoan - Specific loan type for business loans
 * Implements Inheritance OOP principle from base Loan class
 */
public class BusinessLoan extends Loan {
    private static final double MAX_PRINCIPAL = 500000.00;
    private static final double MIN_INTEREST_RATE = 7.0;
    private static final double MAX_INTEREST_RATE = 20.0;

    public BusinessLoan() {
        super("Business Loan");
    }

    public BusinessLoan(int borrowerId, double principalAmount, double interestRate, 
                        int termMonths, LocalDate startDate) {
        super(borrowerId, "Business Loan", principalAmount, interestRate, termMonths, startDate);
    }

    @Override
    public boolean isEligibleForLoan() {
        // Business loan specific eligibility criteria
        return super.isEligibleForLoan() 
                && getPrincipalAmount() <= MAX_PRINCIPAL
                && getInterestRate() >= MIN_INTEREST_RATE
                && getInterestRate() <= MAX_INTEREST_RATE;
    }

    @Override
    public void processEarlyPayment(double amount) {
        // Business loans typically allow early payment without penalties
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
