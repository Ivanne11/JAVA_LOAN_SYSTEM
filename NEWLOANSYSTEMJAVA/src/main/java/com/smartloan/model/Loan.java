package com.smartloan.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Loan - Base class for all loan types
 * Implements Encapsulation OOP principle
 */
public abstract class Loan implements ILoanProcessor {
    private int loanId;
    private int borrowerId;
    private String loanType;
    private double principalAmount;
    private double interestRate;
    private int termMonths;
    private double monthlyPayment;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private LocalDateTime createdAt;

    public Loan() {
        this.createdAt = LocalDateTime.now();
        this.status = "Active";
    }

    public Loan(String loanType) {
        this();
        this.loanType = loanType;
    }

    public Loan(int borrowerId, String loanType, double principalAmount, 
                double interestRate, int termMonths, LocalDate startDate) {
        this.borrowerId = borrowerId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
        this.startDate = startDate;
        this.endDate = startDate.plusMonths(termMonths);
        this.monthlyPayment = calculateMonthlyPayment();
        this.status = "Active";
        this.createdAt = LocalDateTime.now();
    }

    @Override
    public final double calculateMonthlyPayment() {
        // Standard amortization formula: M = P * [r(1+r)^n] / [(1+r)^n - 1]
        // Where: M = monthly payment, P = principal, r = monthly interest rate, n = number of months
        double monthlyRate = (interestRate / 100) / 12;
        double numerator = principalAmount * monthlyRate * Math.pow(1 + monthlyRate, termMonths);
        double denominator = Math.pow(1 + monthlyRate, termMonths) - 1;
        
        BigDecimal result = BigDecimal.valueOf(numerator / denominator)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    @Override
    public double calculateTotalInterest() {
        double totalPayment = monthlyPayment * termMonths;
        BigDecimal result = BigDecimal.valueOf(totalPayment - principalAmount)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    @Override
    public boolean isEligibleForLoan() {
        // Base eligibility check - can be overridden by subclasses
        return principalAmount > 0 && interestRate > 0 && termMonths > 0;
    }

    @Override
    public void processEarlyPayment(double amount) {
        // Recalculate loan after early payment
        if (amount > 0 && amount < principalAmount) {
            principalAmount -= amount;
            monthlyPayment = calculateMonthlyPayment();
        }
    }

    // Getters and Setters (Encapsulation)
    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public void setBorrowerId(int borrowerId) {
        this.borrowerId = borrowerId;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public void setPrincipalAmount(double principalAmount) {
        this.principalAmount = principalAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(int termMonths) {
        this.termMonths = termMonths;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "loanId=" + loanId +
                ", borrowerId=" + borrowerId +
                ", loanType='" + loanType + '\'' +
                ", principalAmount=" + principalAmount +
                ", interestRate=" + interestRate +
                ", termMonths=" + termMonths +
                ", monthlyPayment=" + monthlyPayment +
                ", status='" + status + '\'' +
                '}';
    }
}
