package com.mo.hms.service;

import com.mo.hms.dto.MedicalRecordEncounterDto;

import java.time.LocalDateTime;
import java.util.List;

public interface MedicalRecordEncounterService {
    MedicalRecordEncounterDto createEncounter(MedicalRecordEncounterDto encounterDto);
    MedicalRecordEncounterDto getEncounterById(Long recordId);
    List<MedicalRecordEncounterDto> getAllEncounters();
    List<MedicalRecordEncounterDto> getEncountersByPatientId(Long patientId);
    List<MedicalRecordEncounterDto> getEncountersByDoctorId(Long doctorId);
    List<MedicalRecordEncounterDto> getPatientHistoryInDateRange(Long patientId, LocalDateTime startDateTime, LocalDateTime endDateTime);
    MedicalRecordEncounterDto updateEncounter(Long recordId, MedicalRecordEncounterDto encounterDto);
    void deleteEncounter(Long recordId);


}
