package com.mo.hms.dto;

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
public class MedicalRecordEncounterDto {

    private Long recordId;

    @NotNull(message = "Admission date and time is required")
    private LocalDateTime admissionDate;

    @NotBlank(message = "Clinical notes are required for an encounter")
    @Size(min = 10, message = "Notes must be at least 10 characters long")
    private String notes;

    @NotNull(message = "Patient ID is required for the medical record")
    private Long patientId;

    @NotNull(message = "Doctor ID is required for the medical record")
    private Long doctorId;
}
