package com.smartloan.view;

import com.formdev.flatlaf.FlatDarkLaf;
import com.smartloan.controller.LoginController;

import javax.swing.*;
import java.awt.*;

/**
 * LoginView - Login screen with modern FlatLaf theme
 */
public class LoginView extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton themeToggleButton;
    private boolean isDarkTheme = true;
    private transient LoginController controller;

    @SuppressWarnings("this-escape")
    public LoginView() {
        initializeUI();
    }

    @SuppressWarnings("this-escape")
    public LoginView(LoginController controller) {
        setController(controller);
        initializeUI();
    }

    private void initializeUI() {
        // Set FlatLaf theme
        FlatDarkLaf.setup();
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);

        setTitle("Smart Loan - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 480);
        setMinimumSize(new Dimension(480, 420));
        setLocationRelativeTo(null);
        setResizable(true);

        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, new Color(14, 23, 42),
                                                          0, getHeight(), new Color(15, 118, 110));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Smart Loan");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        JLabel subtitleLabel = new JLabel("Loan Management System");
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(6));
        titlePanel.add(subtitleLabel);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Username field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);

        gbc.gridy = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleTextField(usernameField);
        formPanel.add(usernameField, gbc);

        // Password field
        gbc.gridy = 2;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);

        gbc.gridy = 3;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleTextField(passwordField);
        formPanel.add(passwordField, gbc);

        // Login button
        gbc.gridy = 4;
        gbc.insets = new Insets(20, 10, 10, 10);
        loginButton = createRoundedButton("Login");
        loginButton.addActionListener(e -> handleLogin());
        formPanel.add(loginButton, gbc);

        // Theme toggle button
        gbc.gridy = 5;
        gbc.insets = new Insets(5, 10, 10, 10);
        themeToggleButton = new JButton("Toggle Theme");
        themeToggleButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        themeToggleButton.setContentAreaFilled(false);
        themeToggleButton.setBorderPainted(false);
        themeToggleButton.setForeground(Color.WHITE);
        themeToggleButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        themeToggleButton.addActionListener(e -> toggleTheme());
        formPanel.add(themeToggleButton, gbc);

        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void styleTextField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 100), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        field.setBackground(new Color(255, 255, 255, 230));
        field.setOpaque(true);
    }

    private JButton createRoundedButton(String text) {
        JButton button = new JButton(text) {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getModel().isPressed() ? new Color(46, 125, 246) : 
                             getModel().isRollover() ? new Color(66, 165, 245) : 
                             new Color(33, 150, 243));
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 45));
        return button;
    }

    private void toggleTheme() {
        isDarkTheme = !isDarkTheme;
        if (isDarkTheme) {
            FlatDarkLaf.setup();
            themeToggleButton.setText("Toggle Theme");
        } else {
            FlatDarkLaf.setup();
            themeToggleButton.setText("Toggle Theme");
        }
        SwingUtilities.updateComponentTreeUI(this);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Please enter username and password", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (controller == null) {
            showLoginError("Login controller is not available. Restart the application.");
            return;
        }

        controller.handleLogin(username, password);
    }

    public void setController(LoginController controller) {
        this.controller = controller;
        if (controller != null) {
            controller.setLoginView(this);
        }
    }

    public void showLoginError(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Failed", JOptionPane.ERROR_MESSAGE);
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}
