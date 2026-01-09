package com.example.HealthCareManagement.service;

import com.example.HealthCareManagement.entity.*;
import com.example.HealthCareManagement.repository.*;
import com.example.HealthCareManagement.exception.ResourcesNotFoundException;
import com.example.HealthCareManagement.exception.AvailabilityException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepo;
    private final UserRepository userRepo;
    private final AvailabilityRepository availabilityRepo;

    public AppointmentService(AppointmentRepository ar, UserRepository ur, AvailabilityRepository avr) {
        this.appointmentRepo = ar;
        this.userRepo = ur;
        this.availabilityRepo = avr;
    }

    public Appointment bookAppointment(@org.jetbrains.annotations.NotNull Appointment appointment) {
        // 1. Validate Doctor
        User doctor = userRepo.findById(appointment.getDoctor().getId())
                .orElseThrow(() -> new ResourcesNotFoundException("Invalid Doctor ID!"));

        // 2. Validate Patient
        User patient = userRepo.findById(appointment.getPatient().getId())
                .orElseThrow(() -> new ResourcesNotFoundException("Invalid Patient ID!"));

        // 3. Check Availability (Cross-Validation)
        List<Availability> slots = availabilityRepo.findByDoctorId(doctor.getId());
        boolean isAvailable = slots.stream().anyMatch(s ->
                s.getDate().equals(appointment.getTimeSlot().toLocalDate()) &&
                        !appointment.getTimeSlot().toLocalTime().isBefore(s.getStartTime()) &&
                        !appointment.getTimeSlot().toLocalTime().isAfter(s.getEndTime())
        );

        if (!isAvailable) {
            throw new AvailabilityException("No slots available for this time!");
        }

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setStatus("BOOKED");
        return appointmentRepo.save(appointment);
    }
}