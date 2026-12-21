package com.example.testdemo.service;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private static final Map<String, String> TEST_USERS = Map.of(
            "admin", "admin123",
            "test", "test123"
    );

    public boolean authenticate(String username, String password) {
        return username != null && password != null && password.equals(TEST_USERS.get(username));
    }
}
