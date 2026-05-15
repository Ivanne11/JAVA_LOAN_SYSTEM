package com.smartloan.service;

import com.smartloan.dao.BorrowerDAO;
import com.smartloan.dao.BorrowerDAOImpl;
import com.smartloan.dao.LoanDAO;
import com.smartloan.dao.LoanDAOImpl;
import com.smartloan.dao.TransactionDAO;
import com.smartloan.dao.TransactionDAOImpl;

import java.util.HashMap;
import java.util.Map;

/**
 * DashboardService - Business logic for dashboard analytics
 * Provides data for JFreeChart visualizations
 */
public class DashboardService {
    private final BorrowerDAO borrowerDAO;
    private final LoanDAO loanDAO;
    private final TransactionDAO transactionDAO;

    public DashboardService() {
        this.borrowerDAO = new BorrowerDAOImpl();
        this.loanDAO = new LoanDAOImpl();
        this.transactionDAO = new TransactionDAOImpl();
    }

    public DashboardService(BorrowerDAO borrowerDAO, LoanDAO loanDAO, TransactionDAO transactionDAO) {
        this.borrowerDAO = borrowerDAO;
        this.loanDAO = loanDAO;
        this.transactionDAO = transactionDAO;
    }

    /**
     * Get dashboard statistics
     */
    public Map<String, Object> getDashboardStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalBorrowers", borrowerDAO.findAll().size());
        stats.put("totalLoans", loanDAO.findAll().size());
        stats.put("activeLoans", loanDAO.findByStatus("Active").size());
        stats.put("totalLoanAmount", loanDAO.getTotalLoanAmount());
        stats.put("totalActiveLoans", loanDAO.getTotalActiveLoans());
        stats.put("totalRevenue", transactionDAO.getTotalRevenue());
        stats.put("lowRiskBorrowers", borrowerDAO.findByRiskLevel("Low").size());
        stats.put("mediumRiskBorrowers", borrowerDAO.findByRiskLevel("Medium").size());
        stats.put("highRiskBorrowers", borrowerDAO.findByRiskLevel("High").size());
        
        return stats;
    }

    /**
     * Get loan type distribution for pie chart
     */
    public Map<String, Integer> getLoanTypeDistribution() {
        Map<String, Integer> distribution = new HashMap<>();
        
        distribution.put("Personal Loan", loanDAO.findByLoanType("Personal Loan").size());
        distribution.put("Business Loan", loanDAO.findByLoanType("Business Loan").size());
        distribution.put("Home Loan", loanDAO.findByLoanType("Home Loan").size());
        
        return distribution;
    }

    /**
     * Get risk level distribution for pie chart
     */
    public Map<String, Integer> getRiskLevelDistribution() {
        Map<String, Integer> distribution = new HashMap<>();
        
        distribution.put("Low", borrowerDAO.findByRiskLevel("Low").size());
        distribution.put("Medium", borrowerDAO.findByRiskLevel("Medium").size());
        distribution.put("High", borrowerDAO.findByRiskLevel("High").size());
        
        return distribution;
    }

    /**
     * Calculate default rate (percentage of loans with issues)
     */
    public double calculateDefaultRate() {
        int totalLoans = loanDAO.findAll().size();
        if (totalLoans == 0) {
            return 0.0;
        }
        
        int nonActiveLoans = loanDAO.findByStatus("Defaulted").size() + 
                           loanDAO.findByStatus("Late").size();
        
        return (double) nonActiveLoans / totalLoans * 100;
    }

    /**
     * Get monthly revenue data for line chart
     */
    public Map<String, Double> getMonthlyRevenue() {
        Map<String, Double> monthlyRevenue = new HashMap<>();
        
        // In a real implementation, this would query transactions grouped by month
        // For now, return sample data based on total revenue
        double totalRevenue = transactionDAO.getTotalRevenue();
        monthlyRevenue.put("Jan", totalRevenue * 0.15);
        monthlyRevenue.put("Feb", totalRevenue * 0.12);
        monthlyRevenue.put("Mar", totalRevenue * 0.18);
        monthlyRevenue.put("Apr", totalRevenue * 0.20);
        monthlyRevenue.put("May", totalRevenue * 0.17);
        monthlyRevenue.put("Jun", totalRevenue * 0.18);
        
        return monthlyRevenue;
    }

    /**
     * Get loan status distribution
     */
    public Map<String, Integer> getLoanStatusDistribution() {
        Map<String, Integer> distribution = new HashMap<>();
        
        distribution.put("Active", loanDAO.findByStatus("Active").size());
        distribution.put("Paid Off", loanDAO.findByStatus("Paid Off").size());
        distribution.put("Defaulted", loanDAO.findByStatus("Defaulted").size());
        distribution.put("Late", loanDAO.findByStatus("Late").size());
        
        return distribution;
    }
}
