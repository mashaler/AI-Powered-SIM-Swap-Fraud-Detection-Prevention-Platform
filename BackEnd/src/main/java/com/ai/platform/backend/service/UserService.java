package com.ai.platform.backend.service;

import com.ai.platform.backend.model.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    User findByUsername(String username);
    boolean existsByUsername(String username);
    User createUser(String username, String password, String role);
    List<User> findAllUsers();
    void updateUserRole(Long userId, String role);
}