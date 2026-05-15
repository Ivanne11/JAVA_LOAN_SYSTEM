package com.smartloan.model;

import java.time.LocalDate;

/**
 * PersonalLoan - Specific loan type for personal loans
 * Implements Inheritance OOP principle from base Loan class
 */
public class PersonalLoan extends Loan {
    private static final double MAX_PRINCIPAL = 100000.00;
    private static final double MIN_INTEREST_RATE = 5.0;
    private static final double MAX_INTEREST_RATE = 15.0;

    public PersonalLoan() {
        super("Personal Loan");
    }

    public PersonalLoan(int borrowerId, double principalAmount, double interestRate, 
                       int termMonths, LocalDate startDate) {
        super(borrowerId, "Personal Loan", principalAmount, interestRate, termMonths, startDate);
    }

    @Override
    public boolean isEligibleForLoan() {
        // Personal loan specific eligibility criteria
        return super.isEligibleForLoan() 
                && getPrincipalAmount() <= MAX_PRINCIPAL
                && getInterestRate() >= MIN_INTEREST_RATE
                && getInterestRate() <= MAX_INTEREST_RATE;
    }

    @Override
    public void processEarlyPayment(double amount) {
        // Personal loans may have prepayment penalties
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
