package com.example.HealthCareManagement.repository;

import com.example.HealthCareManagement.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Allows us to fetch all reminders for a specific patient
    List<Notification> findByPatientId(Long patientId);
}