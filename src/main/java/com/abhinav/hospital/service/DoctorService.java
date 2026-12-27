package com.abhinav.hospital.service;

import com.abhinav.hospital.entity.Doctor;
import com.abhinav.hospital.exception.ResourceNotFoundException;
import com.abhinav.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repository;
    public DoctorService(DoctorRepository repository) { this.repository = repository; }
    public Doctor add(Doctor doctor) { return repository.save(doctor); }
    public List<Doctor> findAll() { return repository.findAll(); }
    public Doctor findById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id)); }
}
