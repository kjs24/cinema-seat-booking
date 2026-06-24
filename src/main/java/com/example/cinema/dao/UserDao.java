package com.example.cinema.dao;

import com.example.cinema.model.User;

public interface UserDao {
    User findByUsernameAndPassword(String username, String password);

    boolean existsByUsername(String username);

    void save(String username, String password, String displayName);
}
