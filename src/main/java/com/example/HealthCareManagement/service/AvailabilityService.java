package com.example.HealthCareManagement.service;

import com.example.HealthCareManagement.entity.Availability;
import com.example.HealthCareManagement.repository.AvailabilityRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Marks this as the "Brain" of the operation
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    public Availability addAvailability(Availability availability) {
        return availabilityRepository.save(availability); // Saves the slot [cite: 118]
    }

    public List<Availability> getDoctorSchedule(Long doctorId) {
        return availabilityRepository.findByDoctorId(doctorId); // Shows the schedule [cite: 119]
    }
}