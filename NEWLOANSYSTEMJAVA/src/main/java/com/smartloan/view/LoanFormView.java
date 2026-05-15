package com.smartloan.view;

import com.formdev.flatlaf.FlatIntelliJLaf;
import com.smartloan.controller.LoanController;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

/**
 * LoanFormView - Form for creating new loans
 */
public class LoanFormView extends JDialog {
    private static final long serialVersionUID = 1L;

    private JComboBox<String> borrowerComboBox;
    private JComboBox<String> loanTypeComboBox;
    private JTextField principalField;
    private JTextField interestRateField;
    private JTextField termMonthsField;
    private JTextField startDateField;
    private JLabel monthlyPaymentLabel;
    private JButton calculateButton;
    private JButton saveButton;
    private JButton cancelButton;
    private transient LoanController controller;

    @SuppressWarnings("this-escape")
    public LoanFormView() {
        initializeUI();
    }

    @SuppressWarnings("this-escape")
    public LoanFormView(LoanController controller) {
        this.controller = controller;
        initializeUI();
    }

    private void initializeUI() {
        FlatIntelliJLaf.setup();
        setTitle("Create New Loan");
        setModal(true);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;

        // Borrower
        JLabel borrowerLabel = new JLabel("Borrower:");
        borrowerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(borrowerLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        borrowerComboBox = new JComboBox<>();
        borrowerComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(borrowerComboBox, gbc);

        // Loan Type
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel loanTypeLabel = new JLabel("Loan Type:");
        loanTypeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(loanTypeLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        loanTypeComboBox = new JComboBox<>(new String[]{"Personal Loan", "Business Loan", "Home Loan"});
        loanTypeComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(loanTypeComboBox, gbc);

        // Principal Amount
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JLabel principalLabel = new JLabel("Principal Amount ($):");
        principalLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(principalLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        principalField = createStyledTextField();
        formPanel.add(principalField, gbc);

        // Interest Rate
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        JLabel interestRateLabel = new JLabel("Interest Rate (%):");
        interestRateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(interestRateLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        interestRateField = createStyledTextField();
        formPanel.add(interestRateField, gbc);

        // Term Months
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.3;
        JLabel termMonthsLabel = new JLabel("Term (Months):");
        termMonthsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(termMonthsLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        termMonthsField = createStyledTextField();
        formPanel.add(termMonthsField, gbc);

        // Start Date
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.3;
        JLabel startDateLabel = new JLabel("Start Date (YYYY-MM-DD):");
        startDateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(startDateLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        startDateField = createStyledTextField();
        startDateField.setText(LocalDate.now().toString());
        formPanel.add(startDateField, gbc);

        // Calculate Button
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        calculateButton = createRoundedButton("Calculate Monthly Payment");
        calculateButton.addActionListener(e -> calculateMonthlyPayment());
        formPanel.add(calculateButton, gbc);

        // Monthly Payment Result
        gbc.gridy = 7;
        monthlyPaymentLabel = new JLabel("Monthly Payment: $0.00");
        monthlyPaymentLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        monthlyPaymentLabel.setForeground(new Color(33, 150, 243));
        formPanel.add(monthlyPaymentLabel, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        saveButton = createRoundedButton("Save Loan");
        saveButton.addActionListener(e -> handleSave());
        cancelButton = createRoundedButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return field;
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
                g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 35));
        return button;
    }

    private void calculateMonthlyPayment() {
        try {
            double principal = Double.parseDouble(principalField.getText().trim());
            double rate = Double.parseDouble(interestRateField.getText().trim());
            int months = Integer.parseInt(termMonthsField.getText().trim());

            if (controller != null) {
                double monthlyPayment = controller.calculateMonthlyPayment(principal, rate, months);
                monthlyPaymentLabel.setText(String.format("Monthly Payment: $%.2f", monthlyPayment));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                    "Please enter valid numeric values", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleSave() {
        try {
            String borrower = (String) borrowerComboBox.getSelectedItem();
            String loanType = (String) loanTypeComboBox.getSelectedItem();
            double principal = Double.parseDouble(principalField.getText().trim());
            double rate = Double.parseDouble(interestRateField.getText().trim());
            int months = Integer.parseInt(termMonthsField.getText().trim());
            LocalDate startDate = LocalDate.parse(startDateField.getText().trim());

            if (controller != null) {
                controller.handleSaveLoan(borrower, loanType, principal, rate, months, startDate);
                dispose();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                    "Please enter valid numeric values", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                    "Invalid date format. Use YYYY-MM-DD", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void setController(LoanController controller) {
        this.controller = controller;
    }

    public void populateBorrowers(java.util.List<String> borrowerNames) {
        borrowerComboBox.removeAllItems();
        for (String name : borrowerNames) {
            borrowerComboBox.addItem(name);
        }
    }

    public void clearFields() {
        principalField.setText("");
        interestRateField.setText("");
        termMonthsField.setText("");
        startDateField.setText(LocalDate.now().toString());
        monthlyPaymentLabel.setText("Monthly Payment: $0.00");
    }
}
