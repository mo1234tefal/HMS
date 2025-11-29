package com.mo.hms.controller;

import com.mo.hms.dto.MedicationDto;
import com.mo.hms.service.MedicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;


    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<MedicationDto> createMedication(@Valid @RequestBody MedicationDto medicationDto) {
        MedicationDto createdMedication = medicationService.createMedication(medicationDto);
        return new ResponseEntity<>(createdMedication, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<MedicationDto> getMedicationById(@PathVariable Long id) {
        MedicationDto medication = medicationService.getMedicationById(id);
        return ResponseEntity.ok(medication);
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<MedicationDto>> getAllMedications() {
        List<MedicationDto> medications = medicationService.getAllMedications();
        return ResponseEntity.ok(medications);
    }


    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<MedicationDto>> searchMedications(@RequestParam("name") String namePart) {
        List<MedicationDto> medications = medicationService.searchMedicationsByName(namePart);
        return ResponseEntity.ok(medications);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<MedicationDto> updateMedication(
            @PathVariable Long id,
            @Valid @RequestBody MedicationDto medicationDto) {
        MedicationDto updatedMedication = medicationService.updateMedication(id, medicationDto);
        return ResponseEntity.ok(updatedMedication);
    }

    @PatchMapping("/{id}/stock")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<MedicationDto> updateMedicationStock(
            @PathVariable Long id,
            @RequestBody @Min(value = -10000, message = "Change amount must be reasonable") Integer quantityChange) {

        MedicationDto updatedMedication = medicationService.updateMedicationStock(id, quantityChange);
        return ResponseEntity.ok(updatedMedication);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Void> deleteMedication(@PathVariable Long id) {
        medicationService.deleteMedication(id);
        return ResponseEntity.noContent().build();
    }
}
