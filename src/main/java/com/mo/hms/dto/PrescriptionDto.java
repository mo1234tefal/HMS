package com.mo.hms.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDto {
    private Long id;

    @NotNull(message = "Encounter ID is required")
    private Long encounterId;

    @NotNull(message = "Medication ID is required")
    private Long medicationId;

    @NotBlank(message = "Dosage information is required")
    @Size(max = 50, message = "Dosage cannot exceed 50 characters")
    private String dosage;

    @NotBlank(message = "Frequency is required")
    @Size(max = 50, message = "Frequency cannot exceed 50 characters")
    private String frequency;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;

    @NotNull(message = "Quantity to be dispensed is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
}
