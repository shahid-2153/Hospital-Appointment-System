package com.abhinav.hospital.controller;

import com.abhinav.hospital.entity.Doctor;
import com.abhinav.hospital.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService service;
    public DoctorController(DoctorService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Doctor add(@Valid @RequestBody Doctor doctor) { return service.add(doctor); }
    @GetMapping public List<Doctor> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Doctor getById(@PathVariable Long id) { return service.getById(id); }
}
