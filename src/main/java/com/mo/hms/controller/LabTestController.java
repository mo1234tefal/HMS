package com.mo.hms.controller;

import com.mo.hms.dto.LabTestDto;
import com.mo.hms.service.LabTestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/labtests")
@RequiredArgsConstructor
public class LabTestController {

    private final LabTestService labTestService;


    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<LabTestDto> createLabTest(@Valid @RequestBody LabTestDto labTestDto) {
        LabTestDto createdLabTest = labTestService.createLabTest(labTestDto);
        return new ResponseEntity<>(createdLabTest, HttpStatus.CREATED);
    }



    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<LabTestDto>> getAllLabTests() {
        List<LabTestDto> labTests = labTestService.getAllLabTests();
        return ResponseEntity.ok(labTests);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<LabTestDto> getLabTestById(@PathVariable Long id) {
        LabTestDto labTest = labTestService.getLabTestById(id);
        return ResponseEntity.ok(labTest);
    }



    @GetMapping("/department/{departmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<LabTestDto>> getTestsByDepartmentId(@PathVariable Long departmentId) {
        List<LabTestDto> labTests = labTestService.getTestsByDepartmentId(departmentId);
        return ResponseEntity.ok(labTests);
    }



    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<LabTestDto> updateLabTest(
            @PathVariable Long id,
            @Valid @RequestBody LabTestDto labTestDto) {
        LabTestDto updatedLabTest = labTestService.updateLabTest(id, labTestDto);
        return ResponseEntity.ok(updatedLabTest);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Void> deleteLabTest(@PathVariable Long id) {
        labTestService.deleteLabTest(id);
        return ResponseEntity.noContent().build();
    }
}