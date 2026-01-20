package com.example.HealthCareManagement.service;

import com.example.HealthCareManagement.entity.Appointment;
import com.example.HealthCareManagement.exception.ResourcesNotFoundException;
import com.example.HealthCareManagement.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment bookAppointment(Appointment appointment) {
        appointment.setStatus("Scheduled");
        return appointmentRepository.save(appointment);
    }

    public Appointment rescheduleAppointment(Long appointmentId, LocalDateTime newDate) {
        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourcesNotFoundException("Appointment not found"));
        appt.setAppointmentDate(newDate);
        appt.setStatus("Scheduled");
        return appointmentRepository.save(appt);
    }

    public Appointment cancelAppointment(Long appointmentId) {
        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourcesNotFoundException("Appointment not found"));
        appt.setStatus("Cancelled");
        return appointmentRepository.save(appt);
    }
}