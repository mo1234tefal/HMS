package com.mo.hms.service;


import com.mo.hms.dto.DepartmentDto;
import com.mo.hms.dto.StaffDoctorDto;
import com.mo.hms.entity.Department;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.enums.StaffType;
import com.mo.hms.exception.DepartmentAlreadyExistsException;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.DepartmentMapper;
import com.mo.hms.mapper.StaffDoctorMapper;
import com.mo.hms.repository.DepartmentRepo;
import com.mo.hms.repository.StaffDoctorRepo;
import com.mo.hms.service.DepartmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepo;
    private final StaffDoctorRepo staffDoctorRepo;

    @Transactional
    @Override
    public DepartmentDto createDepartment(DepartmentDto dto) {

        if (departmentRepo.findByDepartmentName(dto.getDepartmentName()).isPresent()) {
            throw new DepartmentAlreadyExistsException("Department with name " + dto.getDepartmentName() + " already exists.");
        }

        Department department = DepartmentMapper.mapToDepartment(dto);
        StaffDoctor hod = null;


        if (dto.getHeadOfDepartmentId() != null) {
            hod = staffDoctorRepo.findById(dto.getHeadOfDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("StaffDoctor (HOD) not found with ID: " + dto.getHeadOfDepartmentId()));
            department.setHeadOfDepartment(hod);
        }

        Department savedDepartment = departmentRepo.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }


    @Override
    public DepartmentDto getDepartmentById(Long departmentId) {
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));
        return DepartmentMapper.mapToDepartmentDto(department);
    }

    @Override
    public DepartmentDto getDepartmentByName(String departmentName) {
        Department department = departmentRepo.findByDepartmentName(departmentName)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with name: " + departmentName));
        return DepartmentMapper.mapToDepartmentDto(department);
    }


    @Override
    public List<DepartmentDto> getAllDepartments() {
        return departmentRepo.findAll().stream()
                .map(DepartmentMapper::mapToDepartmentDto)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto dto) {
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));


        department.setDepartmentName(dto.getDepartmentName());
        department.setLocation(dto.getLocation());


        if (dto.getHeadOfDepartmentId() != null) {
            StaffDoctor hod = staffDoctorRepo.findById(dto.getHeadOfDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("StaffDoctor (HOD) not found with ID: " + dto.getHeadOfDepartmentId()));
            department.setHeadOfDepartment(hod);
        } else if (dto.getHeadOfDepartmentId() == null) {

            department.setHeadOfDepartment(null);
        }

        Department updatedDepartment = departmentRepo.save(department);
        return DepartmentMapper.mapToDepartmentDto(updatedDepartment);
    }

    @Override
    @Transactional
    public DepartmentDto setHeadOfDepartment(Long departmentId, Long staffId) {
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));

        StaffDoctor hod = staffDoctorRepo.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("StaffDoctor not found with ID: " + staffId));

        hod.setStaffType(StaffType.HEAD_OF_DEPARTMENT);
        staffDoctorRepo.save(hod);
        department.setHeadOfDepartment(hod);
        Department updatedDepartment = departmentRepo.save(department);

        return DepartmentMapper.mapToDepartmentDto(updatedDepartment);
    }



    @Override
    public List<StaffDoctorDto> getStaffByDepartment(Long departmentId) {
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));


        return department.getStaffMembers().stream()
                .map(StaffDoctorMapper::mapToStaffDoctorDto)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public void deleteDepartment(Long departmentId) {
        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));


        if (!department.getStaffMembers().isEmpty() || !department.getManagedBeds().isEmpty() || !department.getManagedTests().isEmpty()) {
            throw new RuntimeException("Cannot delete department with associated staff, beds, or tests. Please reassign them first.");
        }


        department.setHeadOfDepartment(null);

        departmentRepo.delete(department);
    }


}
