package com.example.HealthCareManagement.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat; // IMPORTANT: Need this import!
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Availability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor;

    @JsonFormat(pattern = "yyyy-MM-dd") // Matches Postman "2026-01-10"
    private LocalDate date;

    @JsonFormat(pattern = "HH:mm:ss") // Matches Postman "09:00:00"
    private LocalTime startTime;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime endTime;

    public Availability() {} // Empty constructor is required!

    // --- GETTERS AND SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getDoctor() { return doctor; }
    public void setDoctor(User doctor) { this.doctor = doctor; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
}