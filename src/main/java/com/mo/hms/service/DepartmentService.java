package com.mo.hms.service;
import com.mo.hms.dto.DepartmentDto;
import com.mo.hms.dto.StaffDoctorDto;

import java.util.List;

public interface DepartmentService {

    DepartmentDto createDepartment(DepartmentDto departmentDto);


    DepartmentDto getDepartmentById(Long departmentId);


    DepartmentDto getDepartmentByName(String departmentName);


    List<DepartmentDto> getAllDepartments();


    DepartmentDto updateDepartment(Long departmentId, DepartmentDto departmentDto);


    DepartmentDto setHeadOfDepartment(Long departmentId, Long staffId);


    List<StaffDoctorDto> getStaffByDepartment(Long departmentId);


    void deleteDepartment(Long departmentId);
}
