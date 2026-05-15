package com.smartloan.model;

/**
 * User - Concrete implementation of AbstractUser
 * Represents system users (Admin, Manager, Officer)
 */
public class User extends AbstractUser {
    public User() {
        super();
    }

    public User(String username, String passwordHash, String role) {
        super(username, passwordHash, role);
    }

    public User(int userId, String username, String passwordHash, String role) {
        super(userId, username, passwordHash, role);
    }

    @Override
    public boolean canApproveLoans() {
        return "Admin".equals(getRole()) || "Manager".equals(getRole());
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + getUserId() +
                ", username='" + getUsername() + '\'' +
                ", role='" + getRole() + '\'' +
                ", createdAt=" + getCreatedAt() +
                '}';
    }
}
