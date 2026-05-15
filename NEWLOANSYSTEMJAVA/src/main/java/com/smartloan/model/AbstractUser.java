package com.smartloan.model;

import java.time.LocalDateTime;

/**
 * AbstractUser - Abstract base class for all user types
 * Implements Abstraction OOP principle
 */
public abstract class AbstractUser {
    private int userId;
    private String username;
    private String passwordHash;
    private String role;
    private LocalDateTime createdAt;

    public AbstractUser() {
        this.createdAt = LocalDateTime.now();
    }

    public AbstractUser(String username, String passwordHash, String role) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = LocalDateTime.now();
    }

    public AbstractUser(int userId, String username, String passwordHash, String role) {
        this(username, passwordHash, role);
        this.userId = userId;
    }

    // Abstract method - must be implemented by subclasses
    public abstract boolean canApproveLoans();

    // Getters and Setters (Encapsulation)
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
