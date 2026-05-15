package com.smartloan.dao;

import com.smartloan.model.Loan;
import com.smartloan.model.PersonalLoan;
import com.smartloan.model.BusinessLoan;
import com.smartloan.model.HomeLoan;
import com.smartloan.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * LoanDAOImpl - Implementation of LoanDAO interface
 * Handles database operations for Loan entities
 */
public class LoanDAOImpl implements LoanDAO {

    @Override
    public boolean save(Loan loan) {
        String sql = "INSERT INTO loans (borrower_id, loan_type, principal_amount, interest_rate, term_months, monthly_payment, start_date, end_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, loan.getBorrowerId());
            pstmt.setString(2, loan.getLoanType());
            pstmt.setDouble(3, loan.getPrincipalAmount());
            pstmt.setDouble(4, loan.getInterestRate());
            pstmt.setInt(5, loan.getTermMonths());
            pstmt.setDouble(6, loan.getMonthlyPayment());
            pstmt.setDate(7, Date.valueOf(loan.getStartDate()));
            pstmt.setDate(8, Date.valueOf(loan.getEndDate()));
            pstmt.setString(9, loan.getStatus());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        loan.setLoanId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Error saving loan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Loan loan) {
        String sql = "UPDATE loans SET borrower_id = ?, loan_type = ?, principal_amount = ?, interest_rate = ?, term_months = ?, monthly_payment = ?, start_date = ?, end_date = ?, status = ? WHERE loan_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, loan.getBorrowerId());
            pstmt.setString(2, loan.getLoanType());
            pstmt.setDouble(3, loan.getPrincipalAmount());
            pstmt.setDouble(4, loan.getInterestRate());
            pstmt.setInt(5, loan.getTermMonths());
            pstmt.setDouble(6, loan.getMonthlyPayment());
            pstmt.setDate(7, Date.valueOf(loan.getStartDate()));
            pstmt.setDate(8, Date.valueOf(loan.getEndDate()));
            pstmt.setString(9, loan.getStatus());
            pstmt.setInt(10, loan.getLoanId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating loan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int loanId) {
        String sql = "DELETE FROM loans WHERE loan_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, loanId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting loan: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Optional<Loan> findById(int loanId) {
        String sql = "SELECT * FROM loans WHERE loan_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, loanId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToLoan(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding loan by ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Loan> findAll() {
        String sql = "SELECT * FROM loans";
        List<Loan> loans = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                loans.add(mapResultSetToLoan(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all loans: " + e.getMessage());
        }
        return loans;
    }

    @Override
    public List<Loan> findByBorrowerId(int borrowerId) {
        String sql = "SELECT * FROM loans WHERE borrower_id = ?";
        List<Loan> loans = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, borrowerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    loans.add(mapResultSetToLoan(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding loans by borrower ID: " + e.getMessage());
        }
        return loans;
    }

    @Override
    public List<Loan> findByStatus(String status) {
        String sql = "SELECT * FROM loans WHERE status = ?";
        List<Loan> loans = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    loans.add(mapResultSetToLoan(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding loans by status: " + e.getMessage());
        }
        return loans;
    }

    @Override
    public List<Loan> findByLoanType(String loanType) {
        String sql = "SELECT * FROM loans WHERE loan_type = ?";
        List<Loan> loans = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, loanType);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    loans.add(mapResultSetToLoan(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding loans by type: " + e.getMessage());
        }
        return loans;
    }

    @Override
    public double getTotalLoanAmount() {
        String sql = "SELECT SUM(principal_amount) FROM loans";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("Error calculating total loan amount: " + e.getMessage());
        }
        return 0.0;
    }

    @Override
    public double getTotalActiveLoans() {
        String sql = "SELECT SUM(principal_amount) FROM loans WHERE status = 'Active'";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("Error calculating total active loans: " + e.getMessage());
        }
        return 0.0;
    }

    private Loan mapResultSetToLoan(ResultSet rs) throws SQLException {
        String loanType = rs.getString("loan_type");
        Loan loan;
        
        // Create appropriate loan subclass based on type
        switch (loanType) {
            case "Personal Loan":
                loan = new PersonalLoan();
                break;
            case "Business Loan":
                loan = new BusinessLoan();
                break;
            case "Home Loan":
                loan = new HomeLoan();
                break;
            default:
                loan = new PersonalLoan(); // Default to PersonalLoan
        }
        
        loan.setLoanId(rs.getInt("loan_id"));
        loan.setBorrowerId(rs.getInt("borrower_id"));
        loan.setLoanType(loanType);
        loan.setPrincipalAmount(rs.getDouble("principal_amount"));
        loan.setInterestRate(rs.getDouble("interest_rate"));
        loan.setTermMonths(rs.getInt("term_months"));
        loan.setMonthlyPayment(rs.getDouble("monthly_payment"));
        loan.setStartDate(rs.getDate("start_date").toLocalDate());
        loan.setEndDate(rs.getDate("end_date").toLocalDate());
        loan.setStatus(rs.getString("status"));
        loan.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        
        return loan;
    }
}
