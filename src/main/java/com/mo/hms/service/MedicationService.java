package com.mo.hms.service;

import com.mo.hms.dto.MedicationDto;

import java.util.List;

public interface MedicationService {

    MedicationDto createMedication(MedicationDto medicationDto);

    MedicationDto getMedicationById(Long medicationId);

    List<MedicationDto> getAllMedications();

    List<MedicationDto> searchMedicationsByName(String namePart);


    MedicationDto updateMedication(Long medicationId, MedicationDto medicationDto);


    MedicationDto updateMedicationStock(Long medicationId, Integer quantityChange);

    void deleteMedication(Long medicationId);
}
