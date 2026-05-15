package com.smartloan.util;

import java.util.regex.Pattern;

/**
 * InputValidator - Utility class for validating user input using Regex
 * Provides validation for email, phone, currency, and other inputs
 */
public class InputValidator {

    // Regex patterns
    private static final Pattern EMAIL_PATTERN = 
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = 
            Pattern.compile("^[+]?[0-9]{10,15}$");
    private static final Pattern CURRENCY_PATTERN = 
            Pattern.compile("^\\$?\\d{1,3}(,\\d{3})*(\\.\\d{2})?$|^\\d+(\\.\\d{2})?$");
    private static final Pattern NAME_PATTERN = 
            Pattern.compile("^[A-Za-z\\s]{2,50}$");
    private static final Pattern USERNAME_PATTERN = 
            Pattern.compile("^[A-Za-z0-9_]{3,20}$");
    private static final Pattern PERCENTAGE_PATTERN = 
            Pattern.compile("^\\d+(\\.\\d+)?%?$|^\\d+(\\.\\d+)?$");

    /**
     * Validate email address
     * @param email The email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validate phone number
     * @param phone The phone number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        // Remove spaces, dashes, and parentheses for validation
        String cleanedPhone = phone.replaceAll("[\\s\\-\\(\\)]", "");
        return PHONE_PATTERN.matcher(cleanedPhone).matches();
    }

    /**
     * Validate currency amount
     * @param amount The currency amount to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCurrency(String amount) {
        if (amount == null || amount.trim().isEmpty()) {
            return false;
        }
        return CURRENCY_PATTERN.matcher(amount.trim()).matches();
    }

    /**
     * Validate name (first or last)
     * @param name The name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return NAME_PATTERN.matcher(name.trim()).matches();
    }

    /**
     * Validate username
     * @param username The username to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username.trim()).matches();
    }

    /**
     * Validate percentage
     * @param percentage The percentage to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPercentage(String percentage) {
        if (percentage == null || percentage.trim().isEmpty()) {
            return false;
        }
        return PERCENTAGE_PATTERN.matcher(percentage.trim()).matches();
    }

    /**
     * Validate positive number
     * @param number The number to validate
     * @return true if valid and positive, false otherwise
     */
    public static boolean isValidPositiveNumber(String number) {
        if (number == null || number.trim().isEmpty()) {
            return false;
        }
        try {
            double value = Double.parseDouble(number.trim());
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate credit score (1-100)
     * @param creditScore The credit score to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidCreditScore(String creditScore) {
        if (creditScore == null || creditScore.trim().isEmpty()) {
            return false;
        }
        try {
            int score = Integer.parseInt(creditScore.trim());
            return score >= 1 && score <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate loan term in months
     * @param months The term in months to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidLoanTerm(String months) {
        if (months == null || months.trim().isEmpty()) {
            return false;
        }
        try {
            int term = Integer.parseInt(months.trim());
            return term > 0 && term <= 360; // Max 30 years
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Sanitize input to prevent SQL injection
     * @param input The input to sanitize
     * @return The sanitized input
     */
    public static String sanitize(String input) {
        if (input == null) {
            return "";
        }
        return input.replaceAll("[';\"\\\\]", "");
    }

    /**
     * Parse currency string to double
     * @param currency The currency string to parse
     * @return The parsed double value
     */
    public static double parseCurrency(String currency) {
        if (currency == null || currency.trim().isEmpty()) {
            return 0.0;
        }
        // Remove currency symbols and commas
        String cleaned = currency.replaceAll("[^\\d.]", "");
        try {
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
