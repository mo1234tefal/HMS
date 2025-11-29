package com.mo.hms.repository;

import com.mo.hms.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BillingRepo extends JpaRepository<Billing , Long> {
    List<Billing> findByPatient_PatientId(Long patientId);
    Optional<Billing> findByEncounter_RecordId(Long encounterId);
}
