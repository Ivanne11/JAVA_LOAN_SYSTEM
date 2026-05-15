package com.smartloan.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DatabaseConnection - Singleton class for managing database connections
 * Implements Singleton pattern for connection pooling
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private Properties properties;

    private DatabaseConnection() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                // Default configuration if config file not found
                properties.setProperty("db.url", "jdbc:mysql://localhost:3306/smart_loan_db");
                properties.setProperty("db.username", "root");
                properties.setProperty("db.password", "password");
            } else {
                properties.load(input);
            }
        } catch (IOException e) {
            // Use default configuration
            properties.setProperty("db.url", "jdbc:mysql://localhost:3306/smart_loan_db");
            properties.setProperty("db.username", "root");
            properties.setProperty("db.password", "password");
        }
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = properties.getProperty("db.url");
                String username = properties.getProperty("db.username");
                String password = properties.getProperty("db.password");
                connection = DriverManager.getConnection(url, username, password);
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL JDBC Driver not found", e);
            }
        }
        return connection;
    }

    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }

    public void setConnectionDetails(String url, String username, String password) {
        properties.setProperty("db.url", url);
        properties.setProperty("db.username", username);
        properties.setProperty("db.password", password);
        // Close existing connection to force reconnection with new details
        closeConnection();
    }
}
