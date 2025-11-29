package com.mo.hms.repository;

import com.mo.hms.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface PrescriptionRepo extends JpaRepository<Prescription , Long> {
    List<Prescription> findByEncounter_RecordId(Long encounterId);
    List<Prescription> findByMedication_MedicationId(Long medicationId);
}
