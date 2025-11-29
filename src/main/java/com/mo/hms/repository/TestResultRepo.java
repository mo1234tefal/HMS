package com.mo.hms.repository;

import com.mo.hms.entity.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TestResultRepo extends JpaRepository<TestResult ,Long> {
    @Query("SELECT tr FROM TestResult tr WHERE tr.encounter.patient.patientId = :patientId ORDER BY tr.resultDate DESC")
    List<TestResult> findByPatientId(@Param("patientId") Long patientId);
}
