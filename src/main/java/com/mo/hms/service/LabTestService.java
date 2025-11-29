package com.mo.hms.service;

import com.mo.hms.dto.LabTestDto;

import java.util.List;

public interface LabTestService {

    LabTestDto createLabTest(LabTestDto labTestDto);
    LabTestDto getLabTestById(Long testId);
    List<LabTestDto> getAllLabTests();
    LabTestDto updateLabTest(Long testId, LabTestDto labTestDto);
    void deleteLabTest(Long testId);

    List<LabTestDto> getTestsByDepartmentId(Long departmentId);
}
