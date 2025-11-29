package com.mo.hms.mapper;

import com.mo.hms.dto.TestResultDto;
import com.mo.hms.entity.MedicalRecordEncounter;
import com.mo.hms.entity.LabTest;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.entity.TestResult;

public class TestResultMapper {


    private TestResultMapper() {}

    public static TestResultDto mapToTestResultDto(TestResult result) {
        if (result == null) return null;

        Long patientId = result.getEncounter() != null && result.getEncounter().getPatient() != null
                ? result.getEncounter().getPatient().getPatientId()
                : null;
        String patientName = (result.getEncounter() != null && result.getEncounter().getPatient() != null)
                ? result.getEncounter().getPatient().getFirstName() + " " + result.getEncounter().getPatient().getLastName()
                : null;

        return new TestResultDto(
                result.getId(),
                result.getResultValue(),
                result.getResultDate(),
                result.getEncounter() != null ? result.getEncounter().getRecordId() : null,
                result.getLabTest() != null ? result.getLabTest().getTestId() : null,
                result.getInterpretingDoctor() != null ? result.getInterpretingDoctor().getStaffId() : null,
                result.getLabTest() != null ? result.getLabTest().getTestName() : null,
                patientId,
                patientName
        );
    }

    public static TestResult mapToTestResult(
            TestResultDto dto,
            MedicalRecordEncounter encounter,
            LabTest labTest,
            StaffDoctor interpretingDoctor) {

        if (dto == null) return null;

        TestResult result = new TestResult();
        // ID is typically null for creation
        result.setResultValue(dto.getResultValue());
        result.setResultDate(dto.getResultDate());
        result.setEncounter(encounter);
        result.setLabTest(labTest);
        result.setInterpretingDoctor(interpretingDoctor); // Can be null

        return result;
    }

    public static void updateTestResultFromDto(
            TestResultDto dto,
            TestResult existingResult,
            StaffDoctor interpretingDoctor) {

        existingResult.setResultValue(dto.getResultValue());
        existingResult.setResultDate(dto.getResultDate());
        existingResult.setInterpretingDoctor(interpretingDoctor);
    }
}
