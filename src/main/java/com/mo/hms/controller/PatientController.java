package com.mo.hms.controller;

import com.mo.hms.dto.PatientDto;
import com.mo.hms.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/patient")
public class PatientController {
    private final PatientService patientService;

    @PostMapping("/register")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')") // Assuming 'USER' or 'PATIENT' role for self-registration
    public ResponseEntity<PatientDto> registerPatient(@RequestBody @Valid PatientDto patientDto , @RequestParam("userEmail") String userEmail){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(patientService.registerPatient(patientDto , userEmail));
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'DOCTOR')")
    public ResponseEntity<List<PatientDto>> getAllPatients(){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.getAllPatients());
    }
    @GetMapping("/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'DOCTOR', 'PATIENT')")
    public ResponseEntity<PatientDto> getPatientById(@PathVariable("patientId") Long patientId){
        return ResponseEntity.status(HttpStatus.OK).body(patientService.getPatient(patientId));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'DOCTOR')")
    public ResponseEntity<PatientDto> searchPatient(@RequestParam("contactNumber") String contactNumber){
        return ResponseEntity.status(HttpStatus.OK)
                .body(patientService.searchByContactNumber(contactNumber));
    }
    @PutMapping("/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PATIENT')") // Patient can update their own details, Staff/Admin can update any
    public ResponseEntity<PatientDto> updatePatient(@PathVariable("patientId") Long patientId, @RequestBody PatientDto patientDto){
        return ResponseEntity.status(HttpStatus.OK)
                .body(patientService.updatePatient(patientDto , patientId));
    }

    @DeleteMapping("/{patientId}")
    @PreAuthorize("hasAuthority('ADMIN')") // Deletion restricted to Admin
    public ResponseEntity<String> deletePatient(@PathVariable("patientId") Long patientId){
        patientService.deletePatient(patientId);
        return ResponseEntity.status(HttpStatus.OK)
                .body("patient deleted successfully");
    }



}
