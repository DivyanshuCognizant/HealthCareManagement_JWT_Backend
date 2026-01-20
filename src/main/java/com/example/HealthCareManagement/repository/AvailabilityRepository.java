package com.example.HealthCareManagement.repository;

import com.example.HealthCareManagement.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    // Fetches slots for a specific doctor ID
    List<Availability> findByDoctorId(Long doctorId);
}