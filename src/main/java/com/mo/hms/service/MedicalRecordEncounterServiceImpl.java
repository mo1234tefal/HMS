package com.mo.hms.service;

import com.mo.hms.dto.MedicalRecordEncounterDto;
import com.mo.hms.entity.MedicalRecordEncounter;
import com.mo.hms.entity.Patient;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.MedicalRecordEncounterMapper;
import com.mo.hms.repository.MedicalRecordEncounterRepo;
import com.mo.hms.repository.PatientRepo;
import com.mo.hms.repository.StaffDoctorRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class MedicalRecordEncounterServiceImpl implements MedicalRecordEncounterService {

    private final MedicalRecordEncounterRepo encounterRepo;
    private final PatientRepo patientRepo;
    private final StaffDoctorRepo staffDoctorRepo;

    private StaffDoctor getDoctor(Long doctorId) {
        return staffDoctorRepo.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor with ID " + doctorId + " not found."));
    }

    private Patient getPatient(Long patientId) {
        return patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with ID " + patientId + " not found."));
    }

    @Override
    @Transactional
    public MedicalRecordEncounterDto createEncounter(MedicalRecordEncounterDto dto) {

        StaffDoctor doctor = getDoctor(dto.getDoctorId());
        Patient patient = getPatient(dto.getPatientId());


        MedicalRecordEncounter encounter = MedicalRecordEncounterMapper.mapToEntity(dto, patient, doctor);
        MedicalRecordEncounter savedEncounter = encounterRepo.save(encounter);

        return MedicalRecordEncounterMapper.mapToDto(savedEncounter);
    }

    @Override
    @Transactional(readOnly = true)
    public MedicalRecordEncounterDto getEncounterById(Long recordId) {
        MedicalRecordEncounter encounter = encounterRepo.findById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter with ID " + recordId + " not found."));

        return MedicalRecordEncounterMapper.mapToDto(encounter);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordEncounterDto> getAllEncounters() {
        return encounterRepo.findAll().stream()
                .map(MedicalRecordEncounterMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordEncounterDto> getEncountersByPatientId(Long patientId) {

        getPatient(patientId);
        return encounterRepo.findByPatient_PatientIdOrderByAdmissionDateDesc(patientId).stream()
                .map(MedicalRecordEncounterMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordEncounterDto> getEncountersByDoctorId(Long doctorId) {

        getDoctor(doctorId);
        return encounterRepo.findByDoctor_StaffIdOrderByAdmissionDateDesc(doctorId).stream()
                .map(MedicalRecordEncounterMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordEncounterDto> getPatientHistoryInDateRange(Long patientId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        getPatient(patientId);
        return encounterRepo.findByPatient_PatientIdAndAdmissionDateBetweenOrderByAdmissionDateAsc(patientId, startDateTime, endDateTime).stream()
                .map(MedicalRecordEncounterMapper::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MedicalRecordEncounterDto updateEncounter(Long recordId, MedicalRecordEncounterDto dto) {
        MedicalRecordEncounter existingEncounter = encounterRepo.findById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter with ID " + recordId + " not found."));

        StaffDoctor doctor = getDoctor(dto.getDoctorId());
        Patient patient = getPatient(dto.getPatientId());
        existingEncounter.setAdmissionDate(dto.getAdmissionDate());
        existingEncounter.setNotes(dto.getNotes());
        existingEncounter.setPatient(patient);
        existingEncounter.setDoctor(doctor);
        MedicalRecordEncounter updatedEncounter = encounterRepo.save(existingEncounter);
        return MedicalRecordEncounterMapper.mapToDto(updatedEncounter);
    }

    @Override
    @Transactional
    public void deleteEncounter(Long recordId) {
        MedicalRecordEncounter encounter = encounterRepo.findById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter with ID " + recordId + " not found."));
        encounterRepo.delete(encounter);
    }
}