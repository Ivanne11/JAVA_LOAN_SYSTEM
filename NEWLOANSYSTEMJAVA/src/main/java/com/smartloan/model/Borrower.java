package com.smartloan.model;

import java.time.LocalDateTime;

/**
 * Borrower - Represents loan borrowers with encrypted sensitive data
 * Implements Encapsulation OOP principle
 */
public class Borrower {
    private int borrowerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneEncrypted;
    private String addressEncrypted;
    private int creditScore;
    private String riskLevel;
    private LocalDateTime createdAt;

    public Borrower() {
        this.createdAt = LocalDateTime.now();
        this.creditScore = 70;
        this.riskLevel = "Medium";
    }

    public Borrower(String firstName, String lastName, String email, 
                    String phoneEncrypted, String addressEncrypted, int creditScore) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneEncrypted = phoneEncrypted;
        this.addressEncrypted = addressEncrypted;
        this.creditScore = creditScore;
        this.riskLevel = calculateRiskLevel(creditScore);
        this.createdAt = LocalDateTime.now();
    }

    // Auto-calculate risk level based on credit score
    private String calculateRiskLevel(int creditScore) {
        if (creditScore >= 75) {
            return "Low";
        } else if (creditScore >= 50) {
            return "Medium";
        } else {
            return "High";
        }
    }

    // Getters and Setters (Encapsulation)
    public int getBorrowerId() {
        return borrowerId;
    }

    public void setBorrowerId(int borrowerId) {
        this.borrowerId = borrowerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneEncrypted() {
        return phoneEncrypted;
    }

    public void setPhoneEncrypted(String phoneEncrypted) {
        this.phoneEncrypted = phoneEncrypted;
    }

    public String getAddressEncrypted() {
        return addressEncrypted;
    }

    public void setAddressEncrypted(String addressEncrypted) {
        this.addressEncrypted = addressEncrypted;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
        this.riskLevel = calculateRiskLevel(creditScore);
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Borrower{" +
                "borrowerId=" + borrowerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", creditScore=" + creditScore +
                ", riskLevel='" + riskLevel + '\'' +
                '}';
    }
}
