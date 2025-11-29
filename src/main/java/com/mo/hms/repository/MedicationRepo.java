package com.mo.hms.repository;

import com.mo.hms.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MedicationRepo extends JpaRepository<Medication, Long> {
    Optional<Medication> findByName(String name);
    List<Medication> findByNameContainingIgnoreCase(String namePart);
    List<Medication> findByStockQuantityLessThan(Integer quantity);
}
