package com.mo.hms.controller;
import com.mo.hms.dto.DepartmentDto;
import com.mo.hms.dto.StaffDoctorDto;
import com.mo.hms.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;


    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DepartmentDto> createDepartment(@RequestBody DepartmentDto departmentDto) {
        DepartmentDto createdDepartment = departmentService.createDepartment(departmentDto);
        return new ResponseEntity<>(createdDepartment, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable("id") Long departmentId) {
        DepartmentDto departmentDto = departmentService.getDepartmentById(departmentId);
        return ResponseEntity.ok(departmentDto);
    }


    @GetMapping("/name/{name}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<DepartmentDto> getDepartmentByName(@PathVariable("name") String departmentName) {
        DepartmentDto departmentDto = departmentService.getDepartmentByName(departmentName);
        return ResponseEntity.ok(departmentDto);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<DepartmentDto>> getAllDepartments() {
        List<DepartmentDto> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DepartmentDto> updateDepartment(
            @PathVariable("id") Long departmentId,
            @RequestBody DepartmentDto departmentDto) {
        DepartmentDto updatedDepartment = departmentService.updateDepartment(departmentId, departmentDto);
        return ResponseEntity.ok(updatedDepartment);
    }


    @PutMapping("/{id}/hod/{staffId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DepartmentDto> setHeadOfDepartment(
            @PathVariable("id") Long departmentId,
            @PathVariable("staffId") Long staffId) {
        DepartmentDto updatedDepartment = departmentService.setHeadOfDepartment(departmentId, staffId);
        return ResponseEntity.ok(updatedDepartment);
    }


    @GetMapping("/{id}/staff")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<StaffDoctorDto>> getStaffByDepartment(@PathVariable("id") Long departmentId) {
        List<StaffDoctorDto> staff = departmentService.getStaffByDepartment(departmentId);
        return ResponseEntity.ok(staff);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> deleteDepartment(@PathVariable("id") Long departmentId) {
        departmentService.deleteDepartment(departmentId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
