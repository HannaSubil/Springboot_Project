package com.example.healthcare.repository;

import com.example.healthcare.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query("SELECT d FROM Doctor d WHERE " +
            "(:specialty IS NULL OR LOWER(d.specialty) = LOWER(:specialty)) AND " +
            "(:location IS NULL OR LOWER(d.location) = LOWER(:location)) AND " +
            "(:experienceMin IS NULL OR d.experience >= :experienceMin) AND " +
            "(:consultationFeeMax IS NULL OR d.consultationFee <= :consultationFeeMax) AND " +
            "(:availability IS NULL OR LOWER(d.availability) = LOWER(:availability))")
    List<Doctor> searchDoctors(
            @Param("specialty") String specialty,
            @Param("location") String location,
            @Param("experienceMin") Integer experienceMin,
            @Param("consultationFeeMax") Double consultationFeeMax,
            @Param("availability") String availability
    );
}
