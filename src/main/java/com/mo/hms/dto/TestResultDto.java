package com.mo.hms.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResultDto {

    private Long id;
    private String resultValue;

    @NotNull(message = "Result date is mandatory")
    private LocalDateTime resultDate;

    @NotNull(message = "Medical Record Encounter ID is mandatory")
    private Long encounterId;

    @NotNull(message = "Lab Test ID is mandatory")
    private Long labTestId;


    private Long interpretingDoctorId;

    private String labTestName;
    private Long patientId;
    private String patientName;
}
