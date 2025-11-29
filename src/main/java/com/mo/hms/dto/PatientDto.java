package com.mo.hms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.mo.hms.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientDto {
    @NotBlank(message = "first name is mandatory")
    @Size(min = 5, max=  10)
    private String firstName;
    @NotBlank(message="last name is mandatory")
    @Size(min = 5, max=  10)
    private String lastName;

    @NotNull(message = "Date of Birth is mandatory")
    @PastOrPresent(message = "Date of Birth cannot be in the future")
    @JsonFormat(pattern = "yyyy-MM-d")
    private LocalDate dateOfBirth;
    @NotNull(message = "Gender is mandatory")
    private Gender gender;

    @NotBlank(message = "Address is mandatory")
    @Size(max = 100, message = "Address cannot exceed 100 characters")
    public String address;
    @NotBlank(message = "Contact number is mandatory")
    @Pattern(regexp = "^[0-9]{10,20}$", message = "Contact number must be valid")
    public String contactNumber;
    @Size(max = 20, message = "Emergency contact number cannot exceed 20 characters")
    private String emergencyContactNumber;
    @Size(max = 100, message = "Emergency contact name cannot exceed 100 characters")
    private String emergencyContactName;
}
