package com.example.healthcare.controller;

import com.example.healthcare.model.Doctor;
import com.example.healthcare.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepository;

    public DoctorController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @GetMapping("/search")
    public List<Doctor> searchDoctors(
            @RequestParam(required = false) String specialty,
            @RequestParam(required = false) String location,
            @RequestParam(required = false, name = "experience_min") Integer experienceMin,
            @RequestParam(required = false, name = "consultation_fee_max") Double consultationFeeMax,
            @RequestParam(required = false) String availability
    ) {
        return doctorRepository.searchDoctors(specialty, location, experienceMin, consultationFeeMax, availability);
    }
}



