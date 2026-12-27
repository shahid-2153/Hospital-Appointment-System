package com.abhinav.hospital.controller;

import com.abhinav.hospital.entity.Appointment;
import com.abhinav.hospital.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService service;
    public AppointmentController(AppointmentService service) { this.service = service; }

    @PostMapping("/book") @ResponseStatus(HttpStatus.CREATED)
    public Appointment book(@RequestParam Long patientId, @RequestParam Long doctorId,
                            @Valid @RequestBody Appointment request) {
        return service.book(patientId, doctorId, request);
    }
    @GetMapping public List<Appointment> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Appointment getById(@PathVariable Long id) { return service.getById(id); }
    @GetMapping("/patient/{patientId}") public List<Appointment> byPatient(@PathVariable Long patientId) {
        return service.byPatient(patientId);
    }
    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> byDoctor(@PathVariable Long doctorId,
       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.byDoctorAndDate(doctorId, date);
    }
    @PatchMapping("/{id}/cancel") public Appointment cancel(@PathVariable Long id) {
        return service.cancel(id);
    }
}
