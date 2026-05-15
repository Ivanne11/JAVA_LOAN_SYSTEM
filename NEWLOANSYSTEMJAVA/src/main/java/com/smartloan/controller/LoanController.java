package com.smartloan.controller;

import com.smartloan.service.LoanService;
import com.smartloan.service.BorrowerService;
import com.smartloan.model.Borrower;
import com.smartloan.view.LoanFormView;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * LoanController - Handles loan form logic
 */
public class LoanController {
    private final LoanService loanService;
    private final BorrowerService borrowerService;
    private LoanFormView loanFormView;

    public LoanController() {
        this.loanService = new LoanService();
        this.borrowerService = new BorrowerService();
    }

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
        this.borrowerService = new BorrowerService();
    }

    public void setLoanFormView(LoanFormView loanFormView) {
        this.loanFormView = loanFormView;
        populateBorrowers();
    }

    private void populateBorrowers() {
        try {
            List<Borrower> borrowers = borrowerService.getAllBorrowers();
            List<String> borrowerNames = borrowers.stream()
                    .map(b -> b.getFirstName() + " " + b.getLastName() + " (ID: " + b.getBorrowerId() + ")")
                    .collect(Collectors.toList());
            
            if (loanFormView != null) {
                loanFormView.populateBorrowers(borrowerNames);
            }
        } catch (Exception e) {
            System.err.println("Error populating borrowers: " + e.getMessage());
        }
    }

    public double calculateMonthlyPayment(double principal, double rate, int months) {
        return loanService.calculateMonthlyPayment(principal, rate, months);
    }

    public void handleSaveLoan(String borrowerInfo, String loanType, double principal, 
                               double rate, int months, LocalDate startDate) {
        try {
            // Extract borrower ID from the selected string
            int borrowerId = extractBorrowerId(borrowerInfo);
            
            boolean success = loanService.createLoan(borrowerId, loanType, principal, rate, months, startDate);
            
            if (success) {
                javax.swing.JOptionPane.showMessageDialog(loanFormView, 
                        "Loan created successfully!", 
                        "Success", 
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
                loanFormView.clearFields();
            } else {
                javax.swing.JOptionPane.showMessageDialog(loanFormView, 
                        "Failed to create loan", 
                        "Error", 
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(loanFormView, 
                    e.getMessage(), 
                    "Validation Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(loanFormView, 
                    "An error occurred: " + e.getMessage(), 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private int extractBorrowerId(String borrowerInfo) {
        try {
            String idStr = borrowerInfo.substring(borrowerInfo.lastIndexOf("ID: ") + 4, borrowerInfo.lastIndexOf(")"));
            return Integer.parseInt(idStr.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid borrower selection");
        }
    }
}
