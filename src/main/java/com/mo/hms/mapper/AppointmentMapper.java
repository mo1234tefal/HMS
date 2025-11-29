package com.mo.hms.mapper;

import com.mo.hms.dto.AppointmentDto;
import com.mo.hms.entity.Appointment;
import com.mo.hms.entity.Patient;
import com.mo.hms.entity.StaffDoctor;

public class AppointmentMapper {

    private AppointmentMapper() {
    }

    public static AppointmentDto mapToAppointmentDto(Appointment appointment) {

        Long patientId = appointment.getPatient() != null ? appointment.getPatient().getPatientId() : null;
        Long doctorId = appointment.getDoctor() != null ? appointment.getDoctor().getStaffId() : null;

        return new AppointmentDto(
                appointment.getAppointmentId(),
                appointment.getAppointmentDateTime(),
                appointment.getReasonForVisit(),
                appointment.getStatus(),
                appointment.getRoomNumber(),
                patientId,
                doctorId
        );
    }

    public static Appointment mapToAppointment(AppointmentDto dto, Patient patient, StaffDoctor doctor) {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(dto.getAppointmentId());
        appointment.setAppointmentDateTime(dto.getAppointmentDateTime());
        appointment.setReasonForVisit(dto.getReasonForVisit());
        appointment.setStatus(dto.getStatus());
        appointment.setRoomNumber(dto.getRoomNumber());
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        return appointment;
    }
}
