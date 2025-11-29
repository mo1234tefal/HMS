package com.mo.hms.mapper;

import com.mo.hms.dto.LabTestDto;
import com.mo.hms.entity.LabTest;
import com.mo.hms.entity.Department;

public class LabTestMapper {


    private LabTestMapper() {}

    public static LabTestDto mapToLabTestDto(LabTest labTest) {
        if (labTest == null) return null;

        return new LabTestDto(
                labTest.getTestId(),
                labTest.getTestName(),
                labTest.getPrice(),
                labTest.getPerformingDepartment().getDepartmentId()
        );
    }


    public static LabTest mapToLabTest(LabTestDto dto, Department performingDepartment) {
        if (dto == null) return null;

        LabTest labTest = new LabTest();
        labTest.setTestId(dto.getTestId());
        labTest.setTestName(dto.getTestName());
        labTest.setPrice(dto.getPrice());
        labTest.setPerformingDepartment(performingDepartment);
        return labTest;
    }


    public static void updateLabTestFromDto(LabTestDto dto, LabTest existingTest, Department performingDepartment) {
        existingTest.setTestName(dto.getTestName());
        existingTest.setPrice(dto.getPrice());
        existingTest.setPerformingDepartment(performingDepartment);
    }
}
