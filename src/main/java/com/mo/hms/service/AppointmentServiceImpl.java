package com.mo.hms.service;

import com.mo.hms.dto.AppointmentDto;
import com.mo.hms.entity.Appointment;
import com.mo.hms.entity.Patient;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.enums.AppointmentStatus;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.AppointmentMapper;
import com.mo.hms.repository.AppointmentRepo;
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
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepo appointmentRepo;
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
    public AppointmentDto createAppointment(AppointmentDto dto) {

        StaffDoctor doctor = getDoctor(dto.getDoctorId());
        Patient patient = getPatient(dto.getPatientId());

        if (dto.getStatus() == null) {
            dto.setStatus(AppointmentStatus.SCHEDULED);
        }


        Appointment appointment = AppointmentMapper.mapToAppointment(dto, patient, doctor);
        Appointment savedAppointment = appointmentRepo.save(appointment);

        return AppointmentMapper.mapToAppointmentDto(savedAppointment);
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentDto getAppointmentById(Long appointmentId) {
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + appointmentId + " not found."));

        return AppointmentMapper.mapToAppointmentDto(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepo.findAll().stream()
                .map(AppointmentMapper::mapToAppointmentDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto> getAppointmentsByDoctorId(Long doctorId) {
        getDoctor(doctorId);
        return appointmentRepo.findByDoctor_StaffId(doctorId).stream()
                .map(AppointmentMapper::mapToAppointmentDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto> getAppointmentsByPatientId(Long patientId) {

        getPatient(patientId);
        return appointmentRepo.findByPatient_PatientId(patientId).stream()
                .map(AppointmentMapper::mapToAppointmentDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto> getDoctorSchedule(Long doctorId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        getDoctor(doctorId);
        return appointmentRepo.findByDoctor_StaffIdAndAppointmentDateTimeBetween(doctorId, startDateTime, endDateTime).stream()
                .map(AppointmentMapper::mapToAppointmentDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AppointmentDto updateAppointment(Long appointmentId, AppointmentDto dto) {
        Appointment existingAppointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + appointmentId + " not found."));

        StaffDoctor doctor = getDoctor(dto.getDoctorId());
        Patient patient = getPatient(dto.getPatientId());

        existingAppointment.setAppointmentDateTime(dto.getAppointmentDateTime());
        existingAppointment.setReasonForVisit(dto.getReasonForVisit());
        existingAppointment.setStatus(dto.getStatus());
        existingAppointment.setRoomNumber(dto.getRoomNumber());
        existingAppointment.setPatient(patient);
        existingAppointment.setDoctor(doctor);

        Appointment updatedAppointment = appointmentRepo.save(existingAppointment);
        return AppointmentMapper.mapToAppointmentDto(updatedAppointment);
    }

    @Override
    @Transactional
    public AppointmentDto updateAppointmentStatus(Long appointmentId, AppointmentStatus newStatus) {
        Appointment existingAppointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + appointmentId + " not found."));

        existingAppointment.setStatus(newStatus);
        Appointment updatedAppointment = appointmentRepo.save(existingAppointment);
        return AppointmentMapper.mapToAppointmentDto(updatedAppointment);
    }

    @Override
    @Transactional
    public void deleteAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment with ID " + appointmentId + " not found."));

        appointmentRepo.delete(appointment);
    }
}
