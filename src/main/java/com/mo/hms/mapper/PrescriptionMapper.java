package com.mo.hms.mapper;

import com.mo.hms.dto.PrescriptionDto;
import com.mo.hms.entity.Prescription;

public class PrescriptionMapper {

    public static PrescriptionDto mapToPrescriptionDto(Prescription prescription) {
        Long encounterId = prescription.getEncounter() != null ? prescription.getEncounter().getRecordId() : null;
        Long medicationId = prescription.getMedication() != null ? prescription.getMedication().getMedicationId() : null;

        return new PrescriptionDto(
                prescription.getId(),
                encounterId,
                medicationId,
                prescription.getDosage(),
                prescription.getFrequency(),
                prescription.getStartDate(),
                prescription.getEndDate(),
                prescription.getQuantity()
        );
    }


    public static Prescription mapToPrescription(PrescriptionDto dto, Prescription existingPrescription) {
        existingPrescription.setDosage(dto.getDosage());
        existingPrescription.setFrequency(dto.getFrequency());
        existingPrescription.setStartDate(dto.getStartDate());
        existingPrescription.setEndDate(dto.getEndDate());
        existingPrescription.setQuantity(dto.getQuantity());
        return existingPrescription;
    }
}
