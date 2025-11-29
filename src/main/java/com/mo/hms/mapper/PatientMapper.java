package com.mo.hms.mapper;

import com.mo.hms.dto.PatientDto;
import com.mo.hms.entity.Patient;

public class PatientMapper {

    public static Patient mapToPatient(PatientDto patientDto) {
        return Patient.builder()
                .firstName(patientDto.getFirstName())
                .lastName(patientDto.getLastName())
                .gender(patientDto.getGender())
                .address(patientDto.getAddress())
                .contactNumber(patientDto.getContactNumber())
                .dateOfBirth(patientDto.getDateOfBirth())
                .emergencyContactName(patientDto.getEmergencyContactName())
                .emergencyContactNumber(patientDto.getEmergencyContactNumber())
                .build();
    }

    public static PatientDto mapToPatientDto(Patient patient) {
        return PatientDto.builder()
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .gender(patient.getGender())
                .dateOfBirth(patient.getDateOfBirth())
                .contactNumber(patient.getContactNumber())
                .address(patient.getAddress())
                .emergencyContactName(patient.getEmergencyContactName())
                .emergencyContactNumber(patient.getEmergencyContactNumber())
                .build();
    }
}
