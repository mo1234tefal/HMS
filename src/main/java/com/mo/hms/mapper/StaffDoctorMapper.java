package com.mo.hms.mapper;

import com.mo.hms.dto.StaffDoctorDto;
import com.mo.hms.entity.StaffDoctor;

public class StaffDoctorMapper {
    public static StaffDoctorDto mapToStaffDoctorDto(StaffDoctor staffDoctor) {
        return StaffDoctorDto.builder()
                .departmentId(staffDoctor.getDepartment().getDepartmentId())
                .staffType(staffDoctor.getStaffType())
                .contactNumber(staffDoctor.getContactNumber())
                .firstName(staffDoctor.getFirstName())
                .lastName(staffDoctor.getLastName())
                .specialization(staffDoctor.getSpecialization())
                .staffId(staffDoctor.getStaffId())
                .build();
    }

    public static StaffDoctor mapToStaffDoctor(StaffDoctorDto staffDoctorDto) {
        StaffDoctor staffDoctor = new StaffDoctor();

        if (staffDoctorDto.getStaffId() != null) {
            staffDoctor.setStaffId(staffDoctorDto.getStaffId());
        }

        staffDoctor.setStaffType(staffDoctorDto.getStaffType());
        staffDoctor.setFirstName(staffDoctorDto.getFirstName());
        staffDoctor.setLastName(staffDoctorDto.getLastName());
        staffDoctor.setSpecialization(staffDoctorDto.getSpecialization());
        staffDoctor.setContactNumber(staffDoctorDto.getContactNumber());


        return staffDoctor;
    }
}
