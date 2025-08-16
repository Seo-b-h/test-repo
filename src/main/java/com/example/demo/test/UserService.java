package com.example.demo.test;

public interface UserService {
    User findEnabledUser(String username);
    boolean matches(String rawPassword, String passwordHash);
}