package com.smartloan.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * LoanCalculator - Utility class for loan calculations
 * Implements standard amortization formula and early payment recalculation
 */
public class LoanCalculator {

    /**
     * Calculate monthly payment using standard amortization formula
     * M = P * [r(1+r)^n] / [(1+r)^n - 1]
     * @param principal The loan principal amount
     * @param annualRate The annual interest rate (as percentage)
     * @param months The loan term in months
     * @return The monthly payment amount
     */
    public static double calculateMonthlyPayment(double principal, double annualRate, int months) {
        if (principal <= 0 || annualRate <= 0 || months <= 0) {
            throw new IllegalArgumentException("Invalid loan parameters");
        }

        double monthlyRate = (annualRate / 100) / 12;
        double numerator = principal * monthlyRate * Math.pow(1 + monthlyRate, months);
        double denominator = Math.pow(1 + monthlyRate, months) - 1;
        
        BigDecimal result = BigDecimal.valueOf(numerator / denominator)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    /**
     * Calculate total interest over the life of the loan
     * @param principal The loan principal amount
     * @param annualRate The annual interest rate (as percentage)
     * @param months The loan term in months
     * @return The total interest amount
     */
    public static double calculateTotalInterest(double principal, double annualRate, int months) {
        double monthlyPayment = calculateMonthlyPayment(principal, annualRate, months);
        double totalPayment = monthlyPayment * months;
        
        BigDecimal result = BigDecimal.valueOf(totalPayment - principal)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    /**
     * Calculate total payment over the life of the loan
     * @param principal The loan principal amount
     * @param annualRate The annual interest rate (as percentage)
     * @param months The loan term in months
     * @return The total payment amount
     */
    public static double calculateTotalPayment(double principal, double annualRate, int months) {
        double monthlyPayment = calculateMonthlyPayment(principal, annualRate, months);
        
        BigDecimal result = BigDecimal.valueOf(monthlyPayment * months)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    /**
     * Recalculate loan after early payment
     * @param currentPrincipal The current principal balance
     * @param annualRate The annual interest rate (as percentage)
     * @param remainingMonths The remaining months on the loan
     * @param earlyPaymentAmount The early payment amount
     * @return The new monthly payment
     */
    public static double recalculateAfterEarlyPayment(double currentPrincipal, double annualRate, 
                                                       int remainingMonths, double earlyPaymentAmount) {
        if (earlyPaymentAmount <= 0 || earlyPaymentAmount >= currentPrincipal) {
            throw new IllegalArgumentException("Invalid early payment amount");
        }

        double newPrincipal = currentPrincipal - earlyPaymentAmount;
        return calculateMonthlyPayment(newPrincipal, annualRate, remainingMonths);
    }

    /**
     * Generate amortization schedule
     * @param principal The loan principal amount
     * @param annualRate The annual interest rate (as percentage)
     * @param months The loan term in months
     * @param startDate The loan start date
     * @return List of amortization schedule entries
     */
    public static List<AmortizationEntry> generateAmortizationSchedule(
            double principal, double annualRate, int months, LocalDate startDate) {
        
        List<AmortizationEntry> schedule = new ArrayList<>();
        double monthlyPayment = calculateMonthlyPayment(principal, annualRate, months);
        double monthlyRate = (annualRate / 100) / 12;
        double balance = principal;
        LocalDate currentDate = startDate;

        for (int month = 1; month <= months; month++) {
            double interestPayment = balance * monthlyRate;
            double principalPayment = monthlyPayment - interestPayment;
            balance -= principalPayment;

            if (balance < 0) {
                balance = 0;
            }

            currentDate = currentDate.plusMonths(1);
            
            AmortizationEntry entry = new AmortizationEntry(
                    month,
                    currentDate,
                    round(monthlyPayment),
                    round(principalPayment),
                    round(interestPayment),
                    round(balance)
            );
            
            schedule.add(entry);
            
            if (balance == 0) {
                break;
            }
        }

        return schedule;
    }

    /**
     * Calculate how much interest is saved by making an early payment
     * @param principal The current principal
     * @param annualRate The annual interest rate
     * @param remainingMonths The remaining months
     * @param earlyPayment The early payment amount
     * @return The interest saved
     */
    public static double calculateInterestSaved(double principal, double annualRate, 
                                                int remainingMonths, double earlyPayment) {
        double originalInterest = calculateTotalInterest(principal, annualRate, remainingMonths);
        double newPrincipal = principal - earlyPayment;
        double newInterest = calculateTotalInterest(newPrincipal, annualRate, remainingMonths);
        
        BigDecimal result = BigDecimal.valueOf(originalInterest - newInterest)
                .setScale(2, RoundingMode.HALF_UP);
        return result.doubleValue();
    }

    private static double round(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * Inner class to represent an amortization schedule entry
     */
    public static class AmortizationEntry {
        private int monthNumber;
        private LocalDate paymentDate;
        private double monthlyPayment;
        private double principalPayment;
        private double interestPayment;
        private double remainingBalance;

        public AmortizationEntry(int monthNumber, LocalDate paymentDate, double monthlyPayment,
                                double principalPayment, double interestPayment, double remainingBalance) {
            this.monthNumber = monthNumber;
            this.paymentDate = paymentDate;
            this.monthlyPayment = monthlyPayment;
            this.principalPayment = principalPayment;
            this.interestPayment = interestPayment;
            this.remainingBalance = remainingBalance;
        }

        // Getters
        public int getMonthNumber() { return monthNumber; }
        public LocalDate getPaymentDate() { return paymentDate; }
        public double getMonthlyPayment() { return monthlyPayment; }
        public double getPrincipalPayment() { return principalPayment; }
        public double getInterestPayment() { return interestPayment; }
        public double getRemainingBalance() { return remainingBalance; }

        @Override
        public String toString() {
            return String.format("Month %d: Payment=%.2f, Principal=%.2f, Interest=%.2f, Balance=%.2f",
                    monthNumber, monthlyPayment, principalPayment, interestPayment, remainingBalance);
        }
    }
}
