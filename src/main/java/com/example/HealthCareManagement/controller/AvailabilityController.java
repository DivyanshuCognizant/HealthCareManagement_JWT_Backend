package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.Availability;
import com.example.HealthCareManagement.entity.User;
import com.example.HealthCareManagement.repository.AvailabilityRepository;
import com.example.HealthCareManagement.repository.UserRepository;
import com.example.HealthCareManagement.exception.AppointmentException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    private final AvailabilityRepository availabilityRepo;
    private final UserRepository userRepo;

    public AvailabilityController(AvailabilityRepository ar, UserRepository ur) {
        this.availabilityRepo = ar;
        this.userRepo = ur;
    }

    @PostMapping("/add")
    public Availability addAvailability(@RequestBody Availability availability) {
        // 1. Check if a Doctor ID was even sent
        if (availability.getDoctor() == null || availability.getDoctor().getId() == null) {
            throw new AppointmentException("Authentication Required: Please log in as a Doctor.");
        }

        Long docId = availability.getDoctor().getId();

        // 2. Verify the ID belongs to a real user
        User user = userRepo.findById(docId)
                .orElseThrow(() -> new AppointmentException("Session invalid. Please log in again."));

        // 3. SECURE CHECK: Is this user actually a Doctor? (Requirement 8.3)
        if (!"DOCTOR".equalsIgnoreCase(user.getRole())) {
            throw new AppointmentException("Unauthorized: Only registered Doctors can set availability.");
        }

        // 4. If all checks pass, save the availability
        availability.setDoctor(user);
        return availabilityRepo.save(availability);
    }
}