package com.mo.hms.service;

import com.mo.hms.dto.LabTestDto;
import com.mo.hms.entity.Department;
import com.mo.hms.entity.LabTest;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.exception.ValidationException;
import com.mo.hms.mapper.LabTestMapper;
import com.mo.hms.repository.DepartmentRepo;
import com.mo.hms.repository.LabTestRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LabTestServiceImpl implements LabTestService {

    private final LabTestRepo labTestRepo;
    private final DepartmentRepo departmentRepo;

    @Override
    @Transactional
    public LabTestDto createLabTest(LabTestDto dto) {
        if (labTestRepo.existsByTestNameIgnoreCase(dto.getTestName())) {
            try {
                throw new ValidationException("A lab test with the name '" + dto.getTestName() + "' already exists.");
            } catch (ValidationException e) {
                throw new RuntimeException(e);
            }
        }

        Department department = departmentRepo.findById(dto.getPerformingDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getPerformingDepartmentId()));

        LabTest labTest = LabTestMapper.mapToLabTest(dto, department);
        LabTest savedLabTest = labTestRepo.save(labTest);

        return LabTestMapper.mapToLabTestDto(savedLabTest);
    }

    @Override
    public LabTestDto getLabTestById(Long testId) {
        LabTest labTest = labTestRepo.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test not found with ID: " + testId));
        return LabTestMapper.mapToLabTestDto(labTest);
    }

    @Override
    public List<LabTestDto> getAllLabTests() {
        return labTestRepo.findAll().stream()
                .map(LabTestMapper::mapToLabTestDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public LabTestDto updateLabTest(Long testId, LabTestDto dto) {
        LabTest existingTest = labTestRepo.findById(testId)
                .orElseThrow(() -> new ResourceNotFoundException("Lab Test not found with ID: " + testId));
        if (!existingTest.getTestName().equalsIgnoreCase(dto.getTestName()) &&
                labTestRepo.existsByTestNameIgnoreCase(dto.getTestName())) {
            try {
                throw new ValidationException("A lab test with the name '" + dto.getTestName() + "' already exists.");
            } catch (ValidationException e) {
                throw new RuntimeException(e);
            }
        }

        Department department = departmentRepo.findById(dto.getPerformingDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getPerformingDepartmentId()));

        LabTestMapper.updateLabTestFromDto(dto, existingTest, department);
        LabTest updatedTest = labTestRepo.save(existingTest);

        return LabTestMapper.mapToLabTestDto(updatedTest);
    }

    @Override
    @Transactional
    public void deleteLabTest(Long testId) {
        if (!labTestRepo.existsById(testId)) {
            throw new ResourceNotFoundException("Lab Test not found with ID: " + testId);
        }
        labTestRepo.deleteById(testId);
    }

    @Override
    public List<LabTestDto> getTestsByDepartmentId(Long departmentId) {
        return labTestRepo.findByPerformingDepartment_DepartmentId(departmentId).stream()
                .map(LabTestMapper::mapToLabTestDto)
                .collect(Collectors.toList());
    }
}
