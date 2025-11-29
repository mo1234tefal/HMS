package com.mo.hms.dto;

import com.mo.hms.enums.BedStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BedRoomDto {
    private Long bedId;

    @NotBlank(message = "Room number is mandatory")
    @Size(max = 10, message = "Room number cannot exceed 10 characters")
    private String roomNumber;

    @NotNull(message = "Status is mandatory")
    private BedStatus status;

    @NotNull(message = "Department ID is mandatory")
    private Long departmentId;

    private String departmentName;
}
