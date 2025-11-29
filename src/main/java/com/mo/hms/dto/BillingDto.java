package com.mo.hms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillingDto {

    private Long billId;

    @NotNull(message = "Bill date is mandatory")
    private LocalDate billDate;

    @NotNull(message = "Total amount is mandatory")
    @DecimalMin(value = "0.0", inclusive = true, message = "Total amount cannot be negative")
    private BigDecimal totalAmount;

    @NotNull(message = "Patient ID is mandatory")
    private Long patientId;
    private Long encounterId;
}
