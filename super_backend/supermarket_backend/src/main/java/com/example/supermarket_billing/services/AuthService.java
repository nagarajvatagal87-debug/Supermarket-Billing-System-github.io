package com.example.supermarket_billing.services;

import com.example.supermarket_billing.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    // Predefined users
    private Map<String, User> users = new HashMap<>();

    public AuthService() {
        // Initialize predefined users
        users.put("admin", new User("admin", "admin123", "admin"));
        users.put("cashier1", new User("cashier1", "cashier123", "cashier"));
        users.put("cashier2", new User("cashier2", "cashier456", "cashier"));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}