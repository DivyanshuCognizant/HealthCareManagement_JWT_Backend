package com.example.HealthCareManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // [cite: 65]
public class User {

    @Id // [cite: 68]
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // [cite: 68]

    @Column(unique = true)
    private String email; // [cite: 68]

    private String passwordHash; // [cite: 68]

    @Enumerated(EnumType.STRING)
    private Role role; // [cite: 67, 68]

    private String phone; // [cite: 68]

    private String specialization; // [cite: 68]

    // --- 1. Empty Constructor (Required by JPA/Hibernate) ---
    public User() {}

    // --- 2. Getters and Setters (The "Pure Java" way) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
}