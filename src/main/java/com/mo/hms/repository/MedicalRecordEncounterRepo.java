package com.mo.hms.repository;

import com.mo.hms.entity.MedicalRecordEncounter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MedicalRecordEncounterRepo extends JpaRepository<MedicalRecordEncounter , Long> {
    List<MedicalRecordEncounter> findByPatient_PatientIdOrderByAdmissionDateDesc(Long patientId);
    List<MedicalRecordEncounter> findByDoctor_StaffIdOrderByAdmissionDateDesc(Long doctorId);
    List<MedicalRecordEncounter> findByPatient_PatientIdAndAdmissionDateBetweenOrderByAdmissionDateAsc(
            Long patientId, LocalDateTime startDateTime, LocalDateTime endDateTime);
}
