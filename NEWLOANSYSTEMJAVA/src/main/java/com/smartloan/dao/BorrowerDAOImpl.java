package com.smartloan.dao;

import com.smartloan.model.Borrower;
import com.smartloan.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * BorrowerDAOImpl - Implementation of BorrowerDAO interface
 * Handles database operations for Borrower entities
 */
public class BorrowerDAOImpl implements BorrowerDAO {

    @Override
    public boolean save(Borrower borrower) {
        String sql = "INSERT INTO borrowers (first_name, last_name, email, phone_encrypted, address_encrypted, credit_score, risk_level) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, borrower.getFirstName());
            pstmt.setString(2, borrower.getLastName());
            pstmt.setString(3, borrower.getEmail());
            pstmt.setString(4, borrower.getPhoneEncrypted());
            pstmt.setString(5, borrower.getAddressEncrypted());
            pstmt.setInt(6, borrower.getCreditScore());
            pstmt.setString(7, borrower.getRiskLevel());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        borrower.setBorrowerId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Error saving borrower: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Borrower borrower) {
        String sql = "UPDATE borrowers SET first_name = ?, last_name = ?, email = ?, phone_encrypted = ?, address_encrypted = ?, credit_score = ?, risk_level = ? WHERE borrower_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, borrower.getFirstName());
            pstmt.setString(2, borrower.getLastName());
            pstmt.setString(3, borrower.getEmail());
            pstmt.setString(4, borrower.getPhoneEncrypted());
            pstmt.setString(5, borrower.getAddressEncrypted());
            pstmt.setInt(6, borrower.getCreditScore());
            pstmt.setString(7, borrower.getRiskLevel());
            pstmt.setInt(8, borrower.getBorrowerId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating borrower: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int borrowerId) {
        String sql = "DELETE FROM borrowers WHERE borrower_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, borrowerId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting borrower: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Optional<Borrower> findById(int borrowerId) {
        String sql = "SELECT * FROM borrowers WHERE borrower_id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, borrowerId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToBorrower(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding borrower by ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public Optional<Borrower> findByEmail(String email) {
        String sql = "SELECT * FROM borrowers WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToBorrower(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding borrower by email: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Borrower> findAll() {
        String sql = "SELECT * FROM borrowers";
        List<Borrower> borrowers = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                borrowers.add(mapResultSetToBorrower(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error finding all borrowers: " + e.getMessage());
        }
        return borrowers;
    }

    @Override
    public List<Borrower> findByRiskLevel(String riskLevel) {
        String sql = "SELECT * FROM borrowers WHERE risk_level = ?";
        List<Borrower> borrowers = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, riskLevel);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    borrowers.add(mapResultSetToBorrower(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding borrowers by risk level: " + e.getMessage());
        }
        return borrowers;
    }

    @Override
    public List<Borrower> findByCreditScoreRange(int minScore, int maxScore) {
        String sql = "SELECT * FROM borrowers WHERE credit_score BETWEEN ? AND ?";
        List<Borrower> borrowers = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, minScore);
            pstmt.setInt(2, maxScore);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    borrowers.add(mapResultSetToBorrower(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding borrowers by credit score range: " + e.getMessage());
        }
        return borrowers;
    }

    private Borrower mapResultSetToBorrower(ResultSet rs) throws SQLException {
        Borrower borrower = new Borrower();
        borrower.setBorrowerId(rs.getInt("borrower_id"));
        borrower.setFirstName(rs.getString("first_name"));
        borrower.setLastName(rs.getString("last_name"));
        borrower.setEmail(rs.getString("email"));
        borrower.setPhoneEncrypted(rs.getString("phone_encrypted"));
        borrower.setAddressEncrypted(rs.getString("address_encrypted"));
        borrower.setCreditScore(rs.getInt("credit_score"));
        borrower.setRiskLevel(rs.getString("risk_level"));
        borrower.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return borrower;
    }
}
