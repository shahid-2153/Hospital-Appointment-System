package com.abhinav.hospital.service;

import com.abhinav.hospital.entity.*;
import com.abhinav.hospital.exception.DuplicateBookingException;
import com.abhinav.hospital.exception.ResourceNotFoundException;
import com.abhinav.hospital.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointments;
    private final PatientRepository patients;
    private final DoctorRepository doctors;

    public AppointmentService(AppointmentRepository appointments, PatientRepository patients,
                              DoctorRepository doctors) {
        this.appointments = appointments; this.patients = patients; this.doctors = doctors;
    }

    @Transactional
    public Appointment book(Long patientId, Long doctorId, Appointment request) {
        Patient patient = patients.findById(patientId).orElseThrow(() ->
            new ResourceNotFoundException("Patient not found with ID: " + patientId));
        Doctor doctor = doctors.findById(doctorId).orElseThrow(() ->
            new ResourceNotFoundException("Doctor not found with ID: " + doctorId));
        if (request.getAppointmentDate() == null || request.getAppointmentTime() == null)
            throw new IllegalArgumentException("Appointment date and time are required.");
        if (request.getAppointmentDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Appointment date cannot be in the past.");
        boolean taken = appointments.existsByDoctor_IdAndAppointmentDateAndAppointmentTimeAndStatus(
            doctorId, request.getAppointmentDate(), request.getAppointmentTime(), AppointmentStatus.BOOKED);
        if (taken) throw new DuplicateBookingException("This doctor already has a booking at the selected date and time.");
        Appointment appointment = new Appointment(patient, doctor, request.getAppointmentDate(),
            request.getAppointmentTime(), request.getReason());
        return appointments.save(appointment);
    }
    public List<Appointment> getAll() { return appointments.findAll(); }
    public Appointment getById(Long id) {
        return appointments.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Appointment not found with ID: " + id));
    }
    public List<Appointment> byPatient(Long patientId) {
        if (!patients.existsById(patientId)) throw new ResourceNotFoundException("Patient not found with ID: " + patientId);
        return appointments.findByPatient_IdOrderByAppointmentDateAscAppointmentTimeAsc(patientId);
    }
    public List<Appointment> byDoctorAndDate(Long doctorId, LocalDate date) {
        if (!doctors.existsById(doctorId)) throw new ResourceNotFoundException("Doctor not found with ID: " + doctorId);
        return appointments.findByDoctor_IdAndAppointmentDateOrderByAppointmentTimeAsc(doctorId, date);
    }
    @Transactional
    public Appointment cancel(Long id) {
        Appointment appointment = getById(id);
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) throw new IllegalArgumentException("Appointment " + id + " is already cancelled.");
        appointment.setStatus(AppointmentStatus.CANCELLED);
        return appointments.save(appointment);
    }
}
