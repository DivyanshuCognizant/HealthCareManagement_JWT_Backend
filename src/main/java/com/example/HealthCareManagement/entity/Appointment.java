package com.example.HealthCareManagement.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Unique number for this booking

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient; // The person visiting the doctor

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor; // The doctor being visited
    private LocalDateTime appointmentDate;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timeSlot; // When the appointment happens

    private String status; // Can be BOOKED, CANCELLED, or COMPLETED [cite: 27, 72]

    // Mandatory Empty Constructor
    public Appointment() {}

    // --- MANUALLY WRITTEN GETTERS AND SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public User getDoctor() { return doctor; }
    public void setDoctor(User doctor) { this.doctor = doctor; }

    public LocalDateTime getTimeSlot() { return timeSlot; }
    public void setTimeSlot(LocalDateTime timeSlot) { this.timeSlot = timeSlot; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}