package com.smartloan.controller;

import com.smartloan.model.User;
import com.smartloan.service.UserService;
import com.smartloan.view.DashboardView;
import com.smartloan.view.LoginView;

import java.util.Optional;

/**
 * LoginController - Handles login logic and navigation
 */
public class LoginController {
    private final UserService userService;
    private LoginView loginView;

    public LoginController() {
        this.userService = new UserService();
    }

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    public void setLoginView(LoginView loginView) {
        this.loginView = loginView;
    }

    public void handleLogin(String username, String password) {
        try {
            Optional<User> userOpt = userService.authenticateUser(username, password);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                if (loginView != null) {
                    loginView.dispose();
                }
                
                // Open dashboard
                DashboardController dashboardController = new DashboardController();
                DashboardView.User currentUser = new DashboardView.User(user.getUsername());
                DashboardView dashboardView = new DashboardView(dashboardController, currentUser);
                dashboardView.setVisible(true);
            } else {
                showLoginError("Invalid username or password");
            }
        } catch (Exception e) {
            showLoginError("Login failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void handleLogout() {
        // Show login view again
        LoginView newLoginView = new LoginView(this);
        setLoginView(newLoginView);
        newLoginView.setVisible(true);
    }

    private void showLoginError(String message) {
        if (loginView != null) {
            loginView.showLoginError(message);
            loginView.clearFields();
        } else {
            javax.swing.JOptionPane.showMessageDialog(null, message, "Login Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
}
