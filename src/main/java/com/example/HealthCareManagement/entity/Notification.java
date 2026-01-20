package com.example.HealthCareManagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId; // Matches LLD 4.5.2 [cite: 84]

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient; // Matches LLD 4.5.2 [cite: 85, 101]

    @Column(nullable = false)
    private String message; // Matches LLD 4.5.2 [cite: 87]

    private LocalDateTime timestamp; // Matches LLD 4.5.2 [cite: 89]

    public Notification() {}

    // --- Getters and Setters ---
    public Long getNotificationId() { return notificationId; }
    public void setNotificationId(Long id) { this.notificationId = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime ts) { this.timestamp = ts; }
}