package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.User;
import com.example.HealthCareManagement.repository.UserRepository;
import com.example.HealthCareManagement.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepo;
    private final AuthService authService;

    public AdminController(UserRepository userRepo, AuthService authService) {
        this.userRepo = userRepo;
        this.authService = authService;
    }

    /**
     * 1. View all doctors waiting for verification.
     * Doctors with @apollo.com start with enabled = false.
     */
    @GetMapping("/pending-doctors")
    public ResponseEntity<List<User>> getPendingDoctors() {
        List<User> pending = userRepo.findByRole("DOCTOR").stream()
                .filter(u -> !u.isEnabled())
                .collect(Collectors.toList());
        return ResponseEntity.ok(pending);
    }

    /**
     * 2. Approve a specific doctor.
     * This flips the 'enabled' switch to true.
     */
    @PutMapping("/approve/{id}")
    public ResponseEntity<String> approve(@PathVariable Long id) {
        authService.approveUser(id);
        return ResponseEntity.ok("User with ID " + id + " has been approved successfully.");
    }

    /**
     * 3. Oversight: View all registered users (Patients & Doctors).
     */
    @GetMapping("/all-users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepo.findAll());
    }
    public class LoginRequest {
        private String email;
        private String password;
        // Getters and Setters are REQUIRED
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}