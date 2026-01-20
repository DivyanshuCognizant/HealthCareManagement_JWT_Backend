package com.example.HealthCareManagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data // This automatically generates Getters, Setters, and toString()
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Matches PatientID/DoctorID requirements [cite: 39, 63]

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash; // Used for secure login

    private String name; // Required for all profiles [cite: 40]

    private String role; // Can be 'PATIENT' or 'DOCTOR'

    // --- Patient Specific Fields ---
    @Column(length = 1000)
    private String medicalHistory; // Supports Requirement 4.1.3 [cite: 42]

    private String phone; // Supports ContactDetails requirement [cite: 43]

    // --- Doctor Specific Fields ---
    private String specialization; // Supports Requirement 14 [cite: 14]

    // Default Constructor (Required by JPA)
    public User() {}

    // --- MANUAL GETTERS (If you are not using Lombok or if it fails) ---
    // Note: Use 'passwordHash' to match your AuthService login logic

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getMedicalHistory() { return medicalHistory; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }


    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}