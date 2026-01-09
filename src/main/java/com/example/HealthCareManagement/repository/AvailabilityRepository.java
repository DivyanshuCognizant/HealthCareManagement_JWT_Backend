package com.example.HealthCareManagement.repository;

import com.example.HealthCareManagement.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    // Find all free times for one specific doctor
    List<Availability> findByDoctorId(Long doctorId);
}