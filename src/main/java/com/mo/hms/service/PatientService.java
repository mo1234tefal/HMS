package com.mo.hms.service;

import com.mo.hms.dto.PatientDto;
import com.mo.hms.entity.User;

import java.util.List;

public interface PatientService {
    PatientDto registerPatient(PatientDto patientDto ,  String email);

    PatientDto getPatient(Long id);

    PatientDto searchByContactNumber(String contactNumber);

    List<PatientDto> getAllPatients();

    PatientDto updatePatient(PatientDto patientDto , Long patientId);
    void deletePatient(Long patientId);
}
