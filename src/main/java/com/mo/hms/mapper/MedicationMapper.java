package com.mo.hms.mapper;

import com.mo.hms.dto.MedicationDto;
import com.mo.hms.entity.Medication;


public class MedicationMapper {

    public static MedicationDto mapToMedicationDto(Medication medication) {
        return new MedicationDto(
                medication.getMedicationId(),
                medication.getName(),
                medication.getUnitCost(),
                medication.getStockQuantity()
        );
    }

    /**
     * Converts a MedicationDto to a new Medication entity (for creation).
     */
    public static Medication mapToMedication(MedicationDto dto) {
        Medication medication = new Medication();
        // ID is generated
        medication.setName(dto.getName());
        medication.setUnitCost(dto.getUnitCost());
        medication.setStockQuantity(dto.getStockQuantity());
        return medication;
    }

    public static Medication mapToMedication(MedicationDto dto, Medication existingMedication) {
        existingMedication.setName(dto.getName());
        existingMedication.setUnitCost(dto.getUnitCost());
        existingMedication.setStockQuantity(dto.getStockQuantity());
        return existingMedication;
    }
}
