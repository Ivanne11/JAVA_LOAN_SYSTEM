package com.smartloan.controller;

import com.smartloan.service.BorrowerService;
import com.smartloan.view.BorrowerFormView;

/**
 * BorrowerController - Handles borrower form logic
 */
public class BorrowerController {
    private final BorrowerService borrowerService;
    private BorrowerFormView borrowerFormView;

    public BorrowerController() {
        this.borrowerService = new BorrowerService();
    }

    public BorrowerController(BorrowerService borrowerService) {
        this.borrowerService = borrowerService;
    }

    public void setBorrowerFormView(BorrowerFormView borrowerFormView) {
        this.borrowerFormView = borrowerFormView;
    }

    public void handleSaveBorrower(String firstName, String lastName, String email, 
                                    String phone, String address, int creditScore) {
        try {
            boolean success = borrowerService.registerBorrower(firstName, lastName, email, phone, address, creditScore);
            
            if (success) {
                javax.swing.JOptionPane.showMessageDialog(borrowerFormView, 
                        "Borrower registered successfully!", 
                        "Success", 
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
                borrowerFormView.clearFields();
            } else {
                javax.swing.JOptionPane.showMessageDialog(borrowerFormView, 
                        "Failed to register borrower", 
                        "Error", 
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(borrowerFormView, 
                    e.getMessage(), 
                    "Validation Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(borrowerFormView, 
                    "An error occurred: " + e.getMessage(), 
                    "Error", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
