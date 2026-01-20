package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.Notification;
import com.example.HealthCareManagement.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private static final Logger logger = LoggerFactory.getLogger(NotificationController.class);
    private final NotificationRepository notificationRepo;

    public NotificationController(NotificationRepository notificationRepo) {
        this.notificationRepo = notificationRepo;
    }

    /**
     * Requirement 4.5.1: Allows patients to view their dashboard notifications[cite: 78, 104].
     */
    @GetMapping("/patient/{patientId}")
    public List<Notification> getPatientNotifications(@PathVariable Long patientId) {
        logger.info("Dashboard Access: Fetching notifications for Patient ID: {}", patientId);

        // This calls our custom Repository method [cite: 95, 101]
        return notificationRepo.findByPatientId(patientId);
    }
}