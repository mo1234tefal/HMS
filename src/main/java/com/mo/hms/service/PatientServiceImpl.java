package com.mo.hms.service;

import com.mo.hms.dto.PatientDto;
import com.mo.hms.entity.Patient;
import com.mo.hms.entity.User;
import com.mo.hms.enums.Role;
import com.mo.hms.exception.PatientAlreadyExistsException;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.PatientMapper;
import com.mo.hms.repository.PatientRepo;
import com.mo.hms.repository.UserRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.net.UnknownServiceException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{
    private final UserRepo userRepo;
    private final PatientRepo patientRepo;
    @Transactional
    @Override
    public PatientDto registerPatient(PatientDto dto , String email) {
        Patient existingPatient = patientRepo.findByContactNumber(dto.contactNumber).orElse(null);
        if (existingPatient != null && userRepo.findByPatient_PatientId(existingPatient.getPatientId()).isPresent()) {
            throw new PatientAlreadyExistsException("Patient already exists");
        }

        User user = userRepo.findByEmail(email).orElseThrow(()-> new ResourceNotFoundException("user is not found"));

        Patient patient = new Patient();
        patient.setFirstName(dto.getFirstName());
        patient.setLastName(dto.getLastName());
        patient.setGender(dto.getGender());
        patient.setAddress(dto.getAddress());
        patient.setEmergencyContactName(dto.getEmergencyContactName());
        patient.setEmergencyContactNumber(dto.getEmergencyContactNumber());
        patient.setContactNumber(dto.getContactNumber());
        patient.setDateOfBirth(dto.getDateOfBirth());


        patient = patientRepo.save(patient);


        user.setPatient(patient);
        user.setRole(Role.PATIENT);
        userRepo.save(user);

        return PatientMapper.mapToPatientDto(patient);
    }

    @Override
    public PatientDto getPatient(Long id) {
         Patient patient = patientRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("patient is not found exception"));
         return PatientMapper.mapToPatientDto(patient);
    }

    @Override
    public PatientDto searchByContactNumber(String contactNumber) {
        Patient patient = patientRepo.findByContactNumber(contactNumber).orElseThrow(()-> new ResourceNotFoundException("patient is not found exception"));
        return PatientMapper.mapToPatientDto(patient);
    }

    @Override
    public List<PatientDto> getAllPatients() {
        return patientRepo.findAll().stream()
                .map(PatientMapper::mapToPatientDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PatientDto updatePatient(PatientDto patientDto, Long patientId) {
        Patient patient = patientRepo.findById(patientId).orElseThrow(()-> new ResourceNotFoundException("patient is not found exception"));
        patient.setFirstName(patientDto.getFirstName());
        patient.setLastName(patientDto.getLastName());
        patient.setContactNumber(patientDto.getContactNumber());
        patient.setAddress(patientDto.getAddress());
        patient.setDateOfBirth(patientDto.getDateOfBirth());
        patient.setEmergencyContactName(patientDto.getEmergencyContactName());
        patient.setEmergencyContactNumber(patientDto.getEmergencyContactNumber());
        patient.setGender(patientDto.getGender());
        Patient savedPatient = patientRepo.save(patient);
        return PatientMapper.mapToPatientDto(savedPatient);
    }
    @Transactional
    @Override
    public void deletePatient(Long patientId) {

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        User user = patient.getUser();

        if (user != null) {
            user.setPatient(null);
            user.setRole(Role.USER);
            userRepo.save(user);
        }

        patientRepo.delete(patient);
    }


}
