package com.example.HealthCareManagement.controller;

import com.example.HealthCareManagement.entity.Appointment;
import com.example.HealthCareManagement.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/book")
    public String book(@RequestBody Appointment appointment) {
        // 1. Save the appointment first
        Appointment saved = appointmentService.bookAppointment(appointment);

        // 2. Create your special message
        return "Doctor" + saved.getDoctor().getName() + " will see you on " +
                saved.getTimeSlot() + ", please be on time, thank you " +
                saved.getPatient().getName();
    }
}