package com.example.HealthCareManagement.service;

import com.example.HealthCareManagement.entity.User;
import com.example.HealthCareManagement.exception.AppointmentException;
import com.example.HealthCareManagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;

@Service
public class AuthService {

    private final UserRepository userRepo;

    // Email: Standard format validation
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";

    // Password: Min 8 chars, 1 Uppercase, 1 Lowercase, 1 Digit, 1 Special Char
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$";

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User register(User user) {
        // 1. Validate Email Format
        if (user.getEmail() == null || !Pattern.compile(EMAIL_REGEX).matcher(user.getEmail()).matches()) {
            throw new AppointmentException("Invalid email format. Use name@domain.com");
        }

        // 2. Validate Email Uniqueness
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new AppointmentException("Email is already registered in our system.");
        }

        // 3. Validate Password Standards (Requirement 8.3)
        if (user.getPasswordHash() == null || !Pattern.compile(PASSWORD_REGEX).matcher(user.getPasswordHash()).matches()) {
            throw new AppointmentException("Password must be at least 8 characters long, containing a digit, an uppercase letter, and a special character.");
        }

        // 4. Validate Role
        if (user.getRole() == null || (!user.getRole().equalsIgnoreCase("DOCTOR") && !user.getRole().equalsIgnoreCase("PATIENT"))) {
            throw new AppointmentException("Role must be either DOCTOR or PATIENT.");
        }

        return userRepo.save(user);
    }

    public User login(String email, String password) {
        // Find user or throw error
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new AppointmentException("Invalid email or password."));

        // Match Password
        if (!user.getPasswordHash().equals(password)) {
            throw new AppointmentException("Invalid email or password.");
        }

        // Return the user object (Acts as our Session)
        return user;
    }
}