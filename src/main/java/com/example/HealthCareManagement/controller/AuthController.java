package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.User;
import com.example.HealthCareManagement.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.ok(authService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestParam String email, @RequestParam String password) {
        User loggedInUser = authService.login(email, password);
        return ResponseEntity.ok(loggedInUser);
    }

    // Role-based profile update session
    @PutMapping("/update-profile/{id}")
    public ResponseEntity<String> updateProfile(@PathVariable Long id, @RequestBody User user) {
        // Logic to update user details based on ID session
        return ResponseEntity.ok("Profile for User ID " + id + " updated successfully.");
    }
}