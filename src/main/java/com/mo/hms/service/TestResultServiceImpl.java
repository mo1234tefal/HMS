package com.mo.hms.service;

import com.mo.hms.dto.TestResultDto;
import com.mo.hms.entity.MedicalRecordEncounter;
import com.mo.hms.entity.LabTest;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.entity.TestResult;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.TestResultMapper;
import com.mo.hms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TestResultServiceImpl implements TestResultService {

    private final TestResultRepo testResultRepo;
    private final MedicalRecordEncounterRepo encounterRepo;
    private final LabTestRepo labTestRepo;
    private final StaffDoctorRepo staffDoctorRepo;

    @Override
    @Transactional
    public TestResultDto recordTestResult(TestResultDto dto) {
        MedicalRecordEncounter encounter = encounterRepo.findById(dto.getEncounterId())
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter not found with ID: " + dto.getEncounterId()));

        LabTest labTest = labTestRepo.findById(dto.getLabTestId())
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test not found with ID: " + dto.getLabTestId()));

        StaffDoctor interpretingDoctor = null;
        if (dto.getInterpretingDoctorId() != null) {
            interpretingDoctor = staffDoctorRepo.findById(dto.getInterpretingDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Interpreting Doctor not found with ID: " + dto.getInterpretingDoctorId()));
        }

        TestResult result = TestResultMapper.mapToTestResult(dto, encounter, labTest, interpretingDoctor);
        TestResult savedResult = testResultRepo.save(result);

        return TestResultMapper.mapToTestResultDto(savedResult);
    }

    @Override
    public TestResultDto getTestResultById(Long resultId) {
        TestResult result = testResultRepo.findById(resultId)
                .orElseThrow(() -> new ResourceNotFoundException("Test Result not found with ID: " + resultId));

        return TestResultMapper.mapToTestResultDto(result);
    }

    @Override
    public List<TestResultDto> getTestResultsByPatientId(Long patientId) {
        return testResultRepo.findByPatientId(patientId).stream()
                .map(TestResultMapper::mapToTestResultDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TestResultDto updateTestResult(Long resultId, TestResultDto dto) {
        TestResult existingResult = testResultRepo.findById(resultId)
                .orElseThrow(() -> new ResourceNotFoundException("Test Result not found with ID: " + resultId));

        StaffDoctor interpretingDoctor = null;
        if (dto.getInterpretingDoctorId() != null) {
            interpretingDoctor = staffDoctorRepo.findById(dto.getInterpretingDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Interpreting Doctor not found with ID: " + dto.getInterpretingDoctorId()));
        }

        dto.setEncounterId(existingResult.getEncounter().getRecordId());
        dto.setLabTestId(existingResult.getLabTest().getTestId());

        TestResultMapper.updateTestResultFromDto(dto, existingResult, interpretingDoctor);
        TestResult updatedResult = testResultRepo.save(existingResult);

        return TestResultMapper.mapToTestResultDto(updatedResult);
    }

    @Override
    @Transactional
    public void deleteTestResult(Long resultId) {
        if (!testResultRepo.existsById(resultId)) {
            throw new ResourceNotFoundException("Test Result not found with ID: " + resultId);
        }
        testResultRepo.deleteById(resultId);
    }
}
