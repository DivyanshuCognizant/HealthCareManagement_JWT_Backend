package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.Availability;
import com.example.HealthCareManagement.service.AvailabilityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/availability") // The main address for all schedule things
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    // Standard Java Constructor to connect our Service [cite: 117]
    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    // 1. Let a Doctor add a free time slot [cite: 24, 139]
    @PostMapping("/add")
    public Availability addAvailability(@RequestBody Availability availability) {
        return availabilityService.addAvailability(availability);
    }

    // 2. Let a Patient see a Doctor's schedule [cite: 139]
    @GetMapping("/doctor/{doctorId}")
    public List<Availability> getSchedule(@PathVariable Long doctorId) {
        return availabilityService.getDoctorSchedule(doctorId);
    }
}