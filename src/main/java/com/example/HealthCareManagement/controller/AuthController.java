package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.User;
import com.example.HealthCareManagement.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController // Tells Spring this is an API [cite: 130]
@RequestMapping("/auth") // The "Address" for login/register [cite: 132]
public class AuthController {

    private final UserRepository userRepository;

    // This is "Constructor Injection" - The pure Java way to connect the Librarian
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register") // [cite: 132]
    public User register(@RequestBody User user) {
        // .save() is a method given to us by JpaRepository [cite: 90]
        return userRepository.save(user);
    }
}