package com.example.cinema.dao;

import com.example.cinema.model.User;
import java.util.ArrayList;
import java.util.List;

public class MockUserDao implements UserDao {
    private final List<Account> accounts = new ArrayList<>();
    private int nextId = 2;

    public MockUserDao() {
        accounts.add(new Account(1, "demo", "demo1234", "Demo User"));
    }

    @Override
    public User findByUsernameAndPassword(String username, String password) {
        for (Account account : accounts) {
            if (account.username.equals(username) && account.password.equals(password)) {
                return new User(account.id, account.username, account.displayName);
            }
        }
        return null;
    }

    @Override
    public boolean existsByUsername(String username) {
        for (Account account : accounts) {
            if (account.username.equals(username)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void save(String username, String password, String displayName) {
        accounts.add(new Account(nextId++, username, password, displayName));
    }

    private static class Account {
        private final int id;
        private final String username;
        private final String password;
        private final String displayName;

        private Account(int id, String username, String password, String displayName) {
            this.id = id;
            this.username = username;
            this.password = password;
            this.displayName = displayName;
        }
    }
}
