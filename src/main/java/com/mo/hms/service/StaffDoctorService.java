package com.mo.hms.service;

import com.mo.hms.dto.StaffDoctorDto;

import java.util.List;

public interface StaffDoctorService {
    StaffDoctorDto registerStaffDoctor(StaffDoctorDto staffDoctorDto, String email);

    StaffDoctorDto getStaffDoctorById(Long staffId);
    List<StaffDoctorDto> getAllStaffDoctors();
    List<StaffDoctorDto> getStaffDoctorsBySpecialization(String specialization);
    StaffDoctorDto updateStaffDoctor(StaffDoctorDto staffDoctorDto, Long staffId);
    void deleteStaffDoctor(Long staffId);
}
