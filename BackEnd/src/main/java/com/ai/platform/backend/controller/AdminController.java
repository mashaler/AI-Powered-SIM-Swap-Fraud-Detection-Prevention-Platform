package com.ai.platform.backend.controller;

import com.ai.platform.backend.model.FraudAttempt;
import com.ai.platform.backend.model.User;
import com.ai.platform.backend.service.FraudDetectionService;
import com.ai.platform.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private FraudDetectionService fraudDetectionService;

    @Autowired
    private UserService userService;

    @GetMapping("/fraud-attempts")
    public ResponseEntity<List<FraudAttempt>> getAllFraudAttempts() {
        List<FraudAttempt> fraudAttempts = fraudDetectionService.getAllFraudAttempts();
        return ResponseEntity.ok(fraudAttempts);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.findAllUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/users/{userId}/role")
    public ResponseEntity<?> updateUserRole(@PathVariable Long userId, @RequestParam String role) {
        userService.updateUserRole(userId, role);
        return ResponseEntity.ok().build();
    }
}