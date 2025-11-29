package com.mo.hms.service;

import com.mo.hms.dto.PrescriptionDto;
import com.mo.hms.entity.MedicalRecordEncounter;
import com.mo.hms.entity.Medication;
import com.mo.hms.entity.Prescription;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.PrescriptionMapper;
import com.mo.hms.repository.MedicalRecordEncounterRepo;
import com.mo.hms.repository.MedicationRepo;
import com.mo.hms.repository.PrescriptionRepo;
import com.mo.hms.service.MedicationService;
import com.mo.hms.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepo prescriptionRepo;
    private final MedicalRecordEncounterRepo encounterRepo;
    private final MedicationRepo medicationRepo;
    private final MedicationService medicationService;

    @Override
    @Transactional
    public PrescriptionDto createPrescription(PrescriptionDto dto) {

        MedicalRecordEncounter encounter = encounterRepo.findById(dto.getEncounterId())
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter not found with ID: " + dto.getEncounterId()));

        Medication medication = medicationRepo.findById(dto.getMedicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with ID: " + dto.getMedicationId()));



        Prescription prescription = new Prescription();
        prescription.setEncounter(encounter);
        prescription.setMedication(medication);
        prescription.setDosage(dto.getDosage());
        prescription.setFrequency(dto.getFrequency());
        prescription.setStartDate(dto.getStartDate());
        prescription.setEndDate(dto.getEndDate());
        prescription.setQuantity(dto.getQuantity());


        medicationService.updateMedicationStock(dto.getMedicationId(), -dto.getQuantity());

        Prescription savedPrescription = prescriptionRepo.save(prescription);
        return PrescriptionMapper.mapToPrescriptionDto(savedPrescription);
    }

    @Override
    public PrescriptionDto getPrescriptionById(Long id) {
        Prescription prescription = prescriptionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with ID: " + id));

        return PrescriptionMapper.mapToPrescriptionDto(prescription);
    }

    @Override
    public List<PrescriptionDto> getPrescriptionsByEncounterId(Long encounterId) {
        return prescriptionRepo.findByEncounter_RecordId(encounterId).stream()
                .map(PrescriptionMapper::mapToPrescriptionDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PrescriptionDto updatePrescription(Long id, PrescriptionDto dto) {
        Prescription existingPrescription = prescriptionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with ID: " + id));


        Integer oldQuantity = existingPrescription.getQuantity();
        Integer newQuantity = dto.getQuantity();


        PrescriptionMapper.mapToPrescription(dto, existingPrescription);


        if (!oldQuantity.equals(newQuantity)) {

            int quantityDifference = newQuantity - oldQuantity;


            Integer stockAdjustment = -quantityDifference;

            medicationService.updateMedicationStock(
                    existingPrescription.getMedication().getMedicationId(),
                    stockAdjustment
            );
        }


        Prescription savedPrescription = prescriptionRepo.save(existingPrescription);
        return PrescriptionMapper.mapToPrescriptionDto(savedPrescription);
    }

    @Override
    @Transactional
    public void deletePrescription(Long id) {
        Prescription prescription = prescriptionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with ID: " + id));


        medicationService.updateMedicationStock(
                prescription.getMedication().getMedicationId(),
                prescription.getQuantity()
        );

        prescriptionRepo.delete(prescription);
    }
}