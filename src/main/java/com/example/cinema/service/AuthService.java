package com.example.cinema.service;

import com.example.cinema.dao.UserDao;
import com.example.cinema.model.User;

public class AuthService {
    private final UserDao userDao;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User login(String username, String password) {
        if (isBlank(username) || isBlank(password)) {
            return null;
        }
        return userDao.findByUsernameAndPassword(username.trim(), password);
    }

    public void signup(String username, String password, String displayName) {
        if (isBlank(username) || isBlank(password) || isBlank(displayName)) {
            throw new IllegalArgumentException("All fields are required");
        }
        if (userDao.existsByUsername(username.trim())) {
            throw new IllegalArgumentException("Username already exists");
        }
        userDao.save(username.trim(), password, displayName.trim());
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
