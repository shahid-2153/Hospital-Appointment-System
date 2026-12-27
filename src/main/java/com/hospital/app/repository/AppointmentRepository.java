package com.hospital.app.repository;

import com.hospital.app.entity.Appointment;
import com.hospital.app.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    boolean existsByDoctor_IdAndAppointmentDateAndAppointmentTimeAndStatus(
        Long doctorId, LocalDate date, LocalTime time, AppointmentStatus status);
    List<Appointment> findByPatient_IdOrderByAppointmentDateAscAppointmentTimeAsc(Long patientId);
    List<Appointment> findByDoctor_IdAndAppointmentDateOrderByAppointmentTimeAsc(Long doctorId, LocalDate date);
}
