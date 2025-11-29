package com.mo.hms.mapper;

import com.mo.hms.dto.DepartmentDto;
import com.mo.hms.entity.Department;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.repository.StaffDoctorRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


public class DepartmentMapper {

    public static DepartmentDto mapToDepartmentDto(Department department) {


        Long headOfDepartmentId = (department.getHeadOfDepartment() != null)
                ? department.getHeadOfDepartment().getStaffId()
                : null;


        return DepartmentDto.builder()
                .departmentName(department.getDepartmentName())
                .headOfDepartmentId(headOfDepartmentId)
                .location(department.getLocation())
                .build();
    }
    public static Department mapToDepartment(DepartmentDto departmentDto) {
        return Department.builder()
                .departmentName(departmentDto.getDepartmentName())
                .location(departmentDto.getLocation())
                .build();
    }
}
