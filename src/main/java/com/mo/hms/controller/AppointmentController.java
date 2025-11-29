package com.mo.hms.controller;

import com.mo.hms.dto.AppointmentDto;
import com.mo.hms.enums.AppointmentStatus;
import com.mo.hms.service.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')") // Typically created by staff/admin
    public ResponseEntity<AppointmentDto> createAppointment(@Valid @RequestBody AppointmentDto appointmentDto) {
        AppointmentDto createdAppointment = appointmentService.createAppointment(appointmentDto);
        return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')") // All roles might need to see a specific appointment, ideally with check for 'PATIENT' on ownership
    public ResponseEntity<AppointmentDto> getAppointmentById(@PathVariable("id") Long id) {
        AppointmentDto appointment = appointmentService.getAppointmentById(id);
        return ResponseEntity.ok(appointment);
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'STAFF')") // Only Admin/Staff can see ALL appointments
    public ResponseEntity<List<AppointmentDto>> getAllAppointments() {
        List<AppointmentDto> appointments = appointmentService.getAllAppointments();
        return ResponseEntity.ok(appointments);
    }


    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')") // Staff/Admin/Doctor (for their own)
    public ResponseEntity<List<AppointmentDto>> getAppointmentsByDoctorId(@PathVariable("doctorId") Long doctorId) {
        List<AppointmentDto> appointments = appointmentService.getAppointmentsByDoctorId(doctorId);
        return ResponseEntity.ok(appointments);
    }


    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')") // Staff/Admin/Doctor/Patient (for their own)
    public ResponseEntity<List<AppointmentDto>> getAppointmentsByPatientId(@PathVariable("patientId") Long patientId) {
        List<AppointmentDto> appointments = appointmentService.getAppointmentsByPatientId(patientId);
        return ResponseEntity.ok(appointments);
    }


    @GetMapping("/doctor/{doctorId}/schedule")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')") // Staff/Admin/Doctor (for their own schedule)
    public ResponseEntity<List<AppointmentDto>> getDoctorSchedule(
            @PathVariable("doctorId") Long doctorId,
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDateTime) {

        List<AppointmentDto> schedule = appointmentService.getDoctorSchedule(doctorId, startDateTime, endDateTime);
        return ResponseEntity.ok(schedule);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')") // Only Staff/Admin can modify
    public ResponseEntity<AppointmentDto> updateAppointment(
            @PathVariable("id") Long id,
            @Valid @RequestBody AppointmentDto appointmentDto) {

        AppointmentDto updatedAppointment = appointmentService.updateAppointment(id, appointmentDto);
        return ResponseEntity.ok(updatedAppointment);
    }


    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')") // Staff/Admin can change status, Doctor can too (e.g., to 'completed')
    public ResponseEntity<AppointmentDto> updateAppointmentStatus(
            @PathVariable("id") Long id,
            @RequestParam("newStatus") AppointmentStatus newStatus) {

        AppointmentDto updatedAppointment = appointmentService.updateAppointmentStatus(id, newStatus);
        return ResponseEntity.ok(updatedAppointment);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')") // Only Staff/Admin can delete
    public ResponseEntity<Void> deleteAppointment(@PathVariable("id") Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}