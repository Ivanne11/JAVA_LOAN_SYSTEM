package com.smartloan.dao;

import com.smartloan.model.User;
import java.util.List;
import java.util.Optional;

/**
 * UserDAO - Data Access Object interface for User operations
 * Implements DAO pattern
 */
public interface UserDAO {
    boolean save(User user);
    boolean update(User user);
    boolean delete(int userId);
    Optional<User> findById(int userId);
    Optional<User> findByUsername(String username);
    List<User> findAll();
    boolean authenticate(String username, String password);
}
