package com.example.HealthCareManagement.repository;

import com.example.HealthCareManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // This gives us the save() and findById() methods automatically! [cite: 94, 115]
}