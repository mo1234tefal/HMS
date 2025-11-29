package com.mo.hms.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DepartmentDto implements Serializable {
    @NotBlank(message = "This is field is mandatory")
    private String departmentName;
    @NotBlank(message = "This is field is mandatory")
    private String location;
    private Long headOfDepartmentId;

}
