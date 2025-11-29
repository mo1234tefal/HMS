package com.mo.hms.repository;

import com.mo.hms.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepo extends JpaRepository<Appointment , Long> {
    List<Appointment> findByDoctor_StaffId(Long doctorId);
    List<Appointment> findByPatient_PatientId(Long patientId);
    List<Appointment> findByDoctor_StaffIdAndAppointmentDateTimeBetween(
            Long doctorId, LocalDateTime startDateTime, LocalDateTime endDateTime);
}
