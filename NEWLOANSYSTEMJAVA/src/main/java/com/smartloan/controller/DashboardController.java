package com.smartloan.controller;

import com.smartloan.service.DashboardService;
import com.smartloan.service.BorrowerService;
import com.smartloan.service.LoanService;
import com.smartloan.service.TransactionService;
import com.smartloan.model.Transaction;
import com.smartloan.view.BorrowerFormView;
import com.smartloan.view.DashboardView;
import com.smartloan.view.LoginView;
import com.smartloan.view.LoanFormView;

import java.util.List;
import java.util.Map;

/**
 * DashboardController - Handles dashboard logic and navigation
 */
public class DashboardController {
    private final DashboardService dashboardService;
    private final BorrowerService borrowerService;
    private final LoanService loanService;
    private final TransactionService transactionService;

    public DashboardController() {
        this.dashboardService = new DashboardService();
        this.borrowerService = new BorrowerService();
        this.loanService = new LoanService();
        this.transactionService = new TransactionService();
    }

    public DashboardController(DashboardService dashboardService, BorrowerService borrowerService, LoanService loanService) {
        this.dashboardService = dashboardService;
        this.borrowerService = borrowerService;
        this.loanService = loanService;
        this.transactionService = new TransactionService();
    }

    public void loadDashboardData() {
        try {
            Map<String, Object> stats = dashboardService.getDashboardStatistics();
            // Update dashboard view with statistics
            System.out.println("Dashboard data loaded: " + stats);
        } catch (Exception e) {
            System.err.println("Error loading dashboard data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void handleNavigation(String menuItem) {
        switch (menuItem) {
            case DashboardView.MENU_DASHBOARD:
                System.out.println("Navigating to Dashboard");
                break;
            case DashboardView.MENU_BORROWERS:
                openBorrowerForm();
                break;
            case DashboardView.MENU_LOANS:
                openLoanForm();
                break;
            case DashboardView.MENU_TRANSACTIONS:
                System.out.println("Navigating to Transactions");
                break;
            case DashboardView.MENU_ANALYTICS:
                System.out.println("Navigating to Analytics");
                break;
            case DashboardView.MENU_SETTINGS:
                System.out.println("Navigating to Settings");
                break;
            case DashboardView.MENU_LOGOUT:
                System.out.println("Logging out");
                break;
            default:
                System.out.println("Unknown menu item: " + menuItem);
        }
    }

    private void openBorrowerForm() {
        BorrowerController borrowerController = new BorrowerController(borrowerService);
        BorrowerFormView borrowerForm = new BorrowerFormView(borrowerController);
        borrowerController.setBorrowerFormView(borrowerForm);
        borrowerForm.setVisible(true);
    }

    private void openLoanForm() {
        LoanController loanController = new LoanController(loanService);
        LoanFormView loanForm = new LoanFormView(loanController);
        loanController.setLoanFormView(loanForm);
        loanForm.setVisible(true);
    }

    public void handleLogout() {
        LoginController loginController = new LoginController();
        LoginView loginView = new LoginView(loginController);
        loginController.setLoginView(loginView);
        loginView.setVisible(true);
    }

    public Map<String, Object> getDashboardStatistics() {
        return dashboardService.getDashboardStatistics();
    }

    public Map<String, Integer> getLoanTypeDistribution() {
        return dashboardService.getLoanTypeDistribution();
    }

    public Map<String, Integer> getRiskLevelDistribution() {
        return dashboardService.getRiskLevelDistribution();
    }

    public Map<String, Integer> getLoanStatusDistribution() {
        return dashboardService.getLoanStatusDistribution();
    }

    public Map<String, Double> getMonthlyRevenue() {
        return dashboardService.getMonthlyRevenue();
    }

    public double getDefaultRate() {
        return dashboardService.calculateDefaultRate();
    }

    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }
}
