package com.mo.hms.mapper;

import com.mo.hms.dto.MedicalRecordEncounterDto;
import com.mo.hms.entity.MedicalRecordEncounter;
import com.mo.hms.entity.Patient;
import com.mo.hms.entity.StaffDoctor;


public class MedicalRecordEncounterMapper {

    private MedicalRecordEncounterMapper() {
    }


    public static MedicalRecordEncounterDto mapToDto(MedicalRecordEncounter encounter) {
        Long patientId = encounter.getPatient() != null ? encounter.getPatient().getPatientId() : null;
        Long doctorId = encounter.getDoctor() != null ? encounter.getDoctor().getStaffId() : null;

        return new MedicalRecordEncounterDto(
                encounter.getRecordId(),
                encounter.getAdmissionDate(),
                encounter.getNotes(),
                patientId,
                doctorId
        );
    }

    public static MedicalRecordEncounter mapToEntity(MedicalRecordEncounterDto dto, Patient patient, StaffDoctor doctor) {
        MedicalRecordEncounter encounter = new MedicalRecordEncounter();
        encounter.setRecordId(dto.getRecordId());
        encounter.setAdmissionDate(dto.getAdmissionDate());
        encounter.setNotes(dto.getNotes());
        encounter.setPatient(patient);
        encounter.setDoctor(doctor);
        return encounter;
    }
}