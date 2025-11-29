package com.mo.hms.controller;

import com.mo.hms.dto.TestResultDto;
import com.mo.hms.service.TestResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // Added Import
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testresults")
@RequiredArgsConstructor
public class TestResultController {

    private final TestResultService testResultService;


    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<TestResultDto> recordTestResult(@Valid @RequestBody TestResultDto testResultDto) {
        TestResultDto createdResult = testResultService.recordTestResult(testResultDto);
        return new ResponseEntity<>(createdResult, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<TestResultDto> getTestResultById(@PathVariable Long id) {
        TestResultDto result = testResultService.getTestResultById(id);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<List<TestResultDto>> getTestResultsByPatientId(@PathVariable Long patientId) {
        List<TestResultDto> results = testResultService.getTestResultsByPatientId(patientId);
        return ResponseEntity.ok(results);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<TestResultDto> updateTestResult(
            @PathVariable Long id,
            @Valid @RequestBody TestResultDto testResultDto) {
        TestResultDto updatedResult = testResultService.updateTestResult(id, testResultDto);
        return ResponseEntity.ok(updatedResult);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Void> deleteTestResult(@PathVariable Long id) {
        testResultService.deleteTestResult(id);
        return ResponseEntity.noContent().build();
    }
}