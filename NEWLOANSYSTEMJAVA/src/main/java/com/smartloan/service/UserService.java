package com.smartloan.service;

import com.smartloan.dao.UserDAO;
import com.smartloan.dao.UserDAOImpl;
import com.smartloan.model.User;
import com.smartloan.util.PasswordHasher;
import com.smartloan.util.InputValidator;

import java.util.List;
import java.util.Optional;

/**
 * UserService - Business logic layer for User operations
 */
public class UserService {
    private final UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAOImpl();
    }

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public boolean registerUser(String username, String password, String role) {
        if (!InputValidator.isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username");
        }
        if (!PasswordHasher.isPasswordStrong(password)) {
            throw new IllegalArgumentException("Password does not meet strength requirements");
        }

        Optional<User> existingUser = userDAO.findByUsername(username);
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        String hashedPassword = PasswordHasher.hashPassword(password);
        User user = new User(username, hashedPassword, role);
        return userDAO.save(user);
    }

    public Optional<User> authenticateUser(String username, String password) {
        if (!InputValidator.isValidUsername(username)) {
            return Optional.empty();
        }

        if (userDAO.authenticate(username, password)) {
            return userDAO.findByUsername(username);
        }
        return Optional.empty();
    }

    public boolean updateUser(User user) {
        return userDAO.update(user);
    }

    public boolean deleteUser(int userId) {
        return userDAO.delete(userId);
    }

    public Optional<User> getUserById(int userId) {
        return userDAO.findById(userId);
    }

    public Optional<User> getUserByUsername(String username) {
        return userDAO.findByUsername(username);
    }

    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        Optional<User> userOpt = userDAO.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (PasswordHasher.verifyPassword(oldPassword, user.getPasswordHash())) {
                if (PasswordHasher.isPasswordStrong(newPassword)) {
                    user.setPasswordHash(PasswordHasher.hashPassword(newPassword));
                    return userDAO.update(user);
                }
            }
        }
        return false;
    }
}
