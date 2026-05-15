package com.smartloan.dao;

import com.smartloan.model.Borrower;
import java.util.List;
import java.util.Optional;

/**
 * BorrowerDAO - Data Access Object interface for Borrower operations
 * Implements DAO pattern
 */
public interface BorrowerDAO {
    boolean save(Borrower borrower);
    boolean update(Borrower borrower);
    boolean delete(int borrowerId);
    Optional<Borrower> findById(int borrowerId);
    Optional<Borrower> findByEmail(String email);
    List<Borrower> findAll();
    List<Borrower> findByRiskLevel(String riskLevel);
    List<Borrower> findByCreditScoreRange(int minScore, int maxScore);
}
