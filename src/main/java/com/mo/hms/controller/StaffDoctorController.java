package com.mo.hms.controller;

import com.mo.hms.dto.StaffDoctorDto;
import com.mo.hms.service.StaffDoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/doctors")
@RequiredArgsConstructor
public class StaffDoctorController {

    private final StaffDoctorService staffDoctorService;


    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<StaffDoctorDto> registerStaffDoctor(
            @Valid @RequestBody StaffDoctorDto dto,
            @RequestParam String email) {

        StaffDoctorDto savedDto = staffDoctorService.registerStaffDoctor(dto, email);
        return new ResponseEntity<>(savedDto, HttpStatus.CREATED);
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')") // All users may need to see doctors for booking
    public ResponseEntity<List<StaffDoctorDto>> getAllStaffDoctors() {
        List<StaffDoctorDto> doctors = staffDoctorService.getAllStaffDoctors();
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/{staffId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<StaffDoctorDto> getStaffDoctorById(@PathVariable Long staffId) {
        StaffDoctorDto dto = staffDoctorService.getStaffDoctorById(staffId);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<List<StaffDoctorDto>> getStaffDoctorsBySpecialization(
            @RequestParam String specialization) {

        List<StaffDoctorDto> doctors = staffDoctorService.getStaffDoctorsBySpecialization(specialization);
        return ResponseEntity.ok(doctors);
    }


    @PutMapping("/{staffId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<StaffDoctorDto> updateStaffDoctor(
            @Valid @RequestBody StaffDoctorDto dto,
            @PathVariable Long staffId) {

        StaffDoctorDto updatedDto = staffDoctorService.updateStaffDoctor(dto, staffId);
        return ResponseEntity.ok(updatedDto);
    }


    @DeleteMapping("/{staffId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteStaffDoctor(@PathVariable Long staffId) {
        staffDoctorService.deleteStaffDoctor(staffId);
        return ResponseEntity.noContent().build();
    }
}