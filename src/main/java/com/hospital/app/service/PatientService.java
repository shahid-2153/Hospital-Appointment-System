package com.hospital.app.service;

import com.hospital.app.entity.Patient;
import com.hospital.app.exception.DuplicatePatientException;
import com.hospital.app.exception.ResourceNotFoundException;
import com.hospital.app.repository.PatientRepository;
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
