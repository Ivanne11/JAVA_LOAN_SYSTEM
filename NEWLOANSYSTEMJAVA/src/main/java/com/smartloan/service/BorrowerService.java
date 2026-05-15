package com.smartloan.service;

import com.smartloan.dao.BorrowerDAO;
import com.smartloan.dao.BorrowerDAOImpl;
import com.smartloan.model.Borrower;
import com.smartloan.util.DataEncryption;
import com.smartloan.util.InputValidator;

import java.util.List;
import java.util.Optional;

/**
 * BorrowerService - Business logic layer for Borrower operations
 * Implements risk management logic
 */
public class BorrowerService {
    private final BorrowerDAO borrowerDAO;

    public BorrowerService() {
        this.borrowerDAO = new BorrowerDAOImpl();
    }

    public BorrowerService(BorrowerDAO borrowerDAO) {
        this.borrowerDAO = borrowerDAO;
    }

    public boolean registerBorrower(String firstName, String lastName, String email, 
                                     String phone, String address, int creditScore) {
        if (!InputValidator.isValidName(firstName) || !InputValidator.isValidName(lastName)) {
            throw new IllegalArgumentException("Invalid name");
        }
        if (!InputValidator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (!InputValidator.isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (!InputValidator.isValidCreditScore(String.valueOf(creditScore))) {
            throw new IllegalArgumentException("Invalid credit score (must be 1-100)");
        }

        Optional<Borrower> existingBorrower = borrowerDAO.findByEmail(email);
        if (existingBorrower.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        // Encrypt sensitive data
        String encryptedPhone = DataEncryption.encrypt(phone);
        String encryptedAddress = DataEncryption.encrypt(address);

        Borrower borrower = new Borrower(firstName, lastName, email, encryptedPhone, encryptedAddress, creditScore);
        return borrowerDAO.save(borrower);
    }

    public boolean updateBorrower(Borrower borrower) {
        return borrowerDAO.update(borrower);
    }

    public boolean deleteBorrower(int borrowerId) {
        return borrowerDAO.delete(borrowerId);
    }

    public Optional<Borrower> getBorrowerById(int borrowerId) {
        return borrowerDAO.findById(borrowerId);
    }

    public Optional<Borrower> getBorrowerByEmail(String email) {
        return borrowerDAO.findByEmail(email);
    }

    public List<Borrower> getAllBorrowers() {
        return borrowerDAO.findAll();
    }

    public List<Borrower> getBorrowersByRiskLevel(String riskLevel) {
        return borrowerDAO.findByRiskLevel(riskLevel);
    }

    public List<Borrower> getBorrowersByCreditScoreRange(int minScore, int maxScore) {
        return borrowerDAO.findByCreditScoreRange(minScore, maxScore);
    }

    /**
     * Decrypt borrower's phone number
     */
    public String decryptPhone(Borrower borrower) {
        return DataEncryption.decrypt(borrower.getPhoneEncrypted());
    }

    /**
     * Decrypt borrower's address
     */
    public String decryptAddress(Borrower borrower) {
        return DataEncryption.decrypt(borrower.getAddressEncrypted());
    }

    /**
     * Assess borrower risk based on credit score
     * Low: 75-100, Medium: 50-74, High: 1-49
     */
    public String assessRisk(int creditScore) {
        if (creditScore >= 75) {
            return "Low";
        } else if (creditScore >= 50) {
            return "Medium";
        } else {
            return "High";
        }
    }

    /**
     * Check if borrower is eligible for a loan based on risk level
     */
    public boolean isEligibleForLoan(Borrower borrower) {
        return !"High".equals(borrower.getRiskLevel());
    }
}
