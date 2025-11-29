package com.mo.hms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BillDetailsDto {
    private String description;
    private BigDecimal amount;
    private String type;
    private Long referenceId;
}
