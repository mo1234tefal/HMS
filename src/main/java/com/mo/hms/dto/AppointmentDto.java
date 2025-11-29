package com.mo.hms.dto;

import com.mo.hms.enums.AppointmentStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDto {

    private Long appointmentId;

    @NotNull(message = "Appointment date and time is required")
    @FutureOrPresent(message = "Appointment date and time must be in the future or present")
    private LocalDateTime appointmentDateTime;

    @NotBlank(message = "Reason for visit is required")
    @Size(max = 500, message = "Reason for visit cannot exceed 500 characters")
    private String reasonForVisit;

    @NotNull(message = "Appointment status is required")
    private AppointmentStatus status;

    @Size(max = 10, message = "Room number cannot exceed 10 characters")
    private String roomNumber;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;
}
