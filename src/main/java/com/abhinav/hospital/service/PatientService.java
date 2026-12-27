package com.abhinav.hospital.service;

import com.abhinav.hospital.entity.Patient;
import com.abhinav.hospital.exception.DuplicatePatientException;
import com.abhinav.hospital.exception.ResourceNotFoundException;
import com.abhinav.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repository;
    public PatientService(PatientRepository repository) { this.repository = repository; }
    public Patient create(Patient patient) {
        if (repository.findByEmailIgnoreCase(patient.getEmail()).isPresent()) throw new DuplicatePatientException("Patient email already exists");
        return repository.save(patient);
    }
    public List<Patient> findAll() { return repository.findAll(); }
    public Patient findById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id)); }
}
