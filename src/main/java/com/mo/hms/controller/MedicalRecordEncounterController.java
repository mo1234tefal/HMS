package com.mo.hms.controller;

import com.mo.hms.dto.MedicalRecordEncounterDto;
import com.mo.hms.service.MedicalRecordEncounterService;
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
@RequestMapping("/api/encounters")
@RequiredArgsConstructor
public class MedicalRecordEncounterController {

    private final MedicalRecordEncounterService encounterService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<MedicalRecordEncounterDto> createEncounter(@Valid @RequestBody MedicalRecordEncounterDto encounterDto) {
        MedicalRecordEncounterDto createdEncounter = encounterService.createEncounter(encounterDto);
        return new ResponseEntity<>(createdEncounter, HttpStatus.CREATED);
    }

    @GetMapping("/{recordId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')") // Patient can see their own
    public ResponseEntity<MedicalRecordEncounterDto> getEncounterById(@PathVariable Long recordId) {
        MedicalRecordEncounterDto encounter = encounterService.getEncounterById(recordId);
        return ResponseEntity.ok(encounter);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')") // Only Admin/Staff can see ALL encounters
    public ResponseEntity<List<MedicalRecordEncounterDto>> getAllEncounters() {
        List<MedicalRecordEncounterDto> encounters = encounterService.getAllEncounters();
        return ResponseEntity.ok(encounters);
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<List<MedicalRecordEncounterDto>> getEncountersByPatientId(@PathVariable Long patientId) {
        List<MedicalRecordEncounterDto> history = encounterService.getEncountersByPatientId(patientId);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/patient/{patientId}/history")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<List<MedicalRecordEncounterDto>> getPatientHistoryInDateRange(
            @PathVariable Long patientId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        List<MedicalRecordEncounterDto> history = encounterService.getPatientHistoryInDateRange(patientId, start, end);
        return ResponseEntity.ok(history);
    }


    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<MedicalRecordEncounterDto>> getEncountersByDoctorId(@PathVariable Long doctorId) {
        List<MedicalRecordEncounterDto> encounters = encounterService.getEncountersByDoctorId(doctorId);
        return ResponseEntity.ok(encounters);
    }


    @PutMapping("/{recordId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<MedicalRecordEncounterDto> updateEncounter(
            @PathVariable Long recordId,
            @Valid @RequestBody MedicalRecordEncounterDto encounterDto) {
        MedicalRecordEncounterDto updatedEncounter = encounterService.updateEncounter(recordId, encounterDto);
        return ResponseEntity.ok(updatedEncounter);
    }

    @DeleteMapping("/{recordId}")
    @PreAuthorize("hasAuthority('ADMIN')") // Deletion is often restricted to high-level admin/data control
    public ResponseEntity<Void> deleteEncounter(@PathVariable Long recordId) {
        encounterService.deleteEncounter(recordId);
        return ResponseEntity.noContent().build();
    }
}
