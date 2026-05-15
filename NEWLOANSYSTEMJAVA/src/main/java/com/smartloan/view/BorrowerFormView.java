package com.smartloan.view;

import com.formdev.flatlaf.FlatIntelliJLaf;
import com.smartloan.controller.BorrowerController;

import javax.swing.*;
import java.awt.*;

/**
 * BorrowerFormView - Form for adding/editing borrowers
 */
public class BorrowerFormView extends JDialog {
    private static final long serialVersionUID = 1L;

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextArea addressArea;
    private JTextField creditScoreField;
    private JButton saveButton;
    private JButton cancelButton;
    private transient BorrowerController controller;

    @SuppressWarnings("this-escape")
    public BorrowerFormView() {
        initializeUI();
    }

    @SuppressWarnings("this-escape")
    public BorrowerFormView(BorrowerController controller) {
        this.controller = controller;
        initializeUI();
    }

    private void initializeUI() {
        FlatIntelliJLaf.setup();
        setTitle("Add New Borrower");
        setModal(true);
        setSize(500, 450);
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

        // First Name
        JLabel firstNameLabel = new JLabel("First Name:");
        firstNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(firstNameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        firstNameField = createStyledTextField();
        formPanel.add(firstNameField, gbc);

        // Last Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel lastNameLabel = new JLabel("Last Name:");
        lastNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(lastNameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        lastNameField = createStyledTextField();
        formPanel.add(lastNameField, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(emailLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        emailField = createStyledTextField();
        formPanel.add(emailField, gbc);

        // Phone
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(phoneLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        phoneField = createStyledTextField();
        formPanel.add(phoneField, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.3;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(addressLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        addressArea = new JTextArea(3, 20);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        JScrollPane addressScroll = new JScrollPane(addressArea);
        formPanel.add(addressScroll, gbc);

        // Credit Score
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.3;
        JLabel creditScoreLabel = new JLabel("Credit Score (1-100):");
        creditScoreLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        formPanel.add(creditScoreLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        creditScoreField = createStyledTextField();
        formPanel.add(creditScoreField, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        saveButton = createRoundedButton("Save");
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
        button.setPreferredSize(new Dimension(100, 35));
        return button;
    }

    private void handleSave() {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressArea.getText().trim();
        String creditScoreStr = creditScoreField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || 
            phone.isEmpty() || address.isEmpty() || creditScoreStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Please fill in all fields", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int creditScore = Integer.parseInt(creditScoreStr);
            if (creditScore < 1 || creditScore > 100) {
                JOptionPane.showMessageDialog(this, 
                        "Credit score must be between 1 and 100", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (controller != null) {
                controller.handleSaveBorrower(firstName, lastName, email, phone, address, creditScore);
                dispose();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                    "Invalid credit score", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void setController(BorrowerController controller) {
        this.controller = controller;
    }

    public void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressArea.setText("");
        creditScoreField.setText("");
    }
}
