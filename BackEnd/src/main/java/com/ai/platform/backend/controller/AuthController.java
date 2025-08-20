package com.ai.platform.backend.controller;

import com.ai.platform.backend.dto.AuthRequest;
import com.ai.platform.backend.dto.AuthResponse;
import com.ai.platform.backend.dto.ApiResponse;
import com.ai.platform.backend.security.JwtUtil;
import com.ai.platform.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest authRequest) {
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Invalid credentials"));
        }

        final UserDetails userDetails = userService.loadUserByUsername(authRequest.getUsername());
        final String jwt = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(new AuthResponse(jwt));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthRequest authRequest) {
        if (userService.existsByUsername(authRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Username already exists"));
        }

        userService.createUser(authRequest.getUsername(), authRequest.getPassword(), "USER");
        return ResponseEntity.ok(new ApiResponse(true, "User registered successfully"));
    }
}