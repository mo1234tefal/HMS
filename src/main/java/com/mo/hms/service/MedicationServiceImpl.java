package com.mo.hms.service;

import com.mo.hms.dto.MedicationDto;
import com.mo.hms.entity.Medication;
import com.mo.hms.exception.DuplicateResourceException;
import com.mo.hms.exception.InsufficientStockException;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.MedicationMapper;
import com.mo.hms.repository.MedicationRepo;
import com.mo.hms.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {

    private final MedicationRepo medicationRepo;

    @Override
    @Transactional
    public MedicationDto createMedication(MedicationDto dto) {
        if (medicationRepo.findByName(dto.getName()).isPresent()) {
            throw new DuplicateResourceException("Medication with name '" + dto.getName() + "' already exists.");
        }

        Medication medication = MedicationMapper.mapToMedication(dto);
        Medication savedMedication = medicationRepo.save(medication);
        return MedicationMapper.mapToMedicationDto(savedMedication);
    }

    @Override
    public MedicationDto getMedicationById(Long medicationId) {
        Medication medication = medicationRepo.findById(medicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with ID: " + medicationId));

        return MedicationMapper.mapToMedicationDto(medication);
    }

    @Override
    public List<MedicationDto> getAllMedications() {
        return medicationRepo.findAll().stream()
                .map(MedicationMapper::mapToMedicationDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MedicationDto> searchMedicationsByName(String namePart) {
        return medicationRepo.findByNameContainingIgnoreCase(namePart).stream()
                .map(MedicationMapper::mapToMedicationDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MedicationDto updateMedication(Long medicationId, MedicationDto dto) {
        Medication existingMedication = medicationRepo.findById(medicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with ID: " + medicationId));


        if (!existingMedication.getName().equalsIgnoreCase(dto.getName())) {
            if (medicationRepo.findByName(dto.getName()).isPresent()) {
                throw new DuplicateResourceException("Medication with name '" + dto.getName() + "' already exists.");
            }
        }

        Medication updatedMedication = MedicationMapper.mapToMedication(dto, existingMedication);
        Medication savedMedication = medicationRepo.save(updatedMedication);
        return MedicationMapper.mapToMedicationDto(savedMedication);
    }

    @Override
    @Transactional
    public MedicationDto updateMedicationStock(Long medicationId, Integer quantityChange) {
        Medication existingMedication = medicationRepo.findById(medicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with ID: " + medicationId));

        int newStock = existingMedication.getStockQuantity() + quantityChange;

        if (newStock < 0) {
            throw new InsufficientStockException("Cannot reduce stock by " + (-quantityChange) +
                    ". Only " + existingMedication.getStockQuantity() + " units are available.");
        }

        existingMedication.setStockQuantity(newStock);
        Medication savedMedication = medicationRepo.save(existingMedication);
        return MedicationMapper.mapToMedicationDto(savedMedication);
    }

    @Override
    public void deleteMedication(Long medicationId) {
        Medication medication = medicationRepo.findById(medicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with ID: " + medicationId));


        medicationRepo.delete(medication);
    }
}
