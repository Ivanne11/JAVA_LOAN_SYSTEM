package com.smartloan;

import com.formdev.flatlaf.FlatDarkLaf;
import com.smartloan.controller.LoginController;
import com.smartloan.view.LoginView;

import javax.swing.*;

/**
 * Main - Application entry point for Smart Loan Management System
 * Production-Ready Java Loan Management System
 */
public class Main {
    public static void main(String[] args) {
        // Set FlatLaf theme for modern UI
        FlatDarkLaf.setup();
        
        // Set system look and feel properties
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 10);

        // Launch application on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Initialize login controller
                LoginController loginController = new LoginController();
                
                // Create and show login view
                LoginView loginView = new LoginView(loginController);
                loginView.setController(loginController);
                loginController.setLoginView(loginView);
                loginView.setVisible(true);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                        "Failed to start application: " + e.getMessage(), 
                        "Startup Error", 
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                System.exit(1);
            }
        });
    }
}
