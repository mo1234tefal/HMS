package com.mo.hms.service;

import com.mo.hms.dto.AppointmentDto;
import com.mo.hms.enums.AppointmentStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {


    AppointmentDto createAppointment(AppointmentDto appointmentDto);


    AppointmentDto getAppointmentById(Long appointmentId);


    List<AppointmentDto> getAllAppointments();


    List<AppointmentDto> getAppointmentsByDoctorId(Long doctorId);


    List<AppointmentDto> getAppointmentsByPatientId(Long patientId);


    List<AppointmentDto> getDoctorSchedule(Long doctorId, LocalDateTime startDateTime, LocalDateTime endDateTime);


    AppointmentDto updateAppointment(Long appointmentId, AppointmentDto appointmentDto);


    AppointmentDto updateAppointmentStatus(Long appointmentId, AppointmentStatus newStatus);


    void deleteAppointment(Long appointmentId);
}
