package com.mo.hms.service;

import com.mo.hms.dto.StaffDoctorDto;
import com.mo.hms.entity.Department;
import com.mo.hms.entity.StaffDoctor;
import com.mo.hms.entity.User;
import com.mo.hms.enums.Role;
import com.mo.hms.exception.DuplicateResourceException;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.StaffDoctorMapper;
import com.mo.hms.repository.DepartmentRepo;
import com.mo.hms.repository.StaffDoctorRepo;
import com.mo.hms.repository.UserRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StaffDoctorServiceImpl implements StaffDoctorService{
    private final StaffDoctorRepo staffDoctorRepo;
    private final DepartmentRepo departmentRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;


    private static final String DEFAULT_STAFF_PASSWORD = "Password123";

    @Override
    @Transactional
    public StaffDoctorDto registerStaffDoctor(StaffDoctorDto dto, String email) {

        User user = userRepo.findByEmail(email).orElseGet(() -> {
            User newUser = User.builder()
                    .email(email)
                    .username(email)
                    .password(passwordEncoder.encode(DEFAULT_STAFF_PASSWORD))
                    .role(Role.USER)
                    .build();
            return userRepo.save(newUser);
        });
        
        if (staffDoctorRepo.findByContactNumber(dto.getContactNumber()).isPresent()) {
            throw new DuplicateResourceException("Staff Doctor already exists with contact number: " + dto.getContactNumber());
        }

        if (user.getStaffDoctor() != null) {
            throw new DuplicateResourceException("This user is already registered as a Staff Doctor.");
        }


        Department department = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getDepartmentId()));

        StaffDoctor staffDoctor = StaffDoctorMapper.mapToStaffDoctor(dto);
        staffDoctor.setDepartment(department);

        StaffDoctor savedStaffDoctor = staffDoctorRepo.save(staffDoctor);


        user.setStaffDoctor(savedStaffDoctor);
        Role staffRole = dto.getStaffType().name().equalsIgnoreCase("DOCTOR") ? Role.DOCTOR : Role.STAFF;
        user.setRole(staffRole);
        userRepo.save(user);

        return StaffDoctorMapper.mapToStaffDoctorDto(savedStaffDoctor);
    }


    @Override
    public StaffDoctorDto getStaffDoctorById(Long staffId) {
        StaffDoctor staffDoctor = staffDoctorRepo.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Doctor not found with ID: " + staffId));


        User user = userRepo.findByStaffDoctor_StaffId(staffId)
                .orElse(new User()); // Use a default empty User if not found

        return StaffDoctorMapper.mapToStaffDoctorDto(staffDoctor);
    }

    @Override
    public List<StaffDoctorDto> getAllStaffDoctors() {
        return staffDoctorRepo.findAll().stream()
                .map(staffDoctor -> {
                    User user = userRepo.findByStaffDoctor_StaffId(staffDoctor.getStaffId()).orElse(new User());
                    return StaffDoctorMapper.mapToStaffDoctorDto(staffDoctor);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<StaffDoctorDto> getStaffDoctorsBySpecialization(String specialization) {
        return staffDoctorRepo.findAll().stream()
                .filter(staffDoctor -> staffDoctor.getSpecialization() != null &&
                        staffDoctor.getSpecialization().equalsIgnoreCase(specialization))
                .map(staffDoctor -> {
                    User user = userRepo.findByStaffDoctor_StaffId(staffDoctor.getStaffId()).orElse(new User());
                    return StaffDoctorMapper.mapToStaffDoctorDto(staffDoctor);
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StaffDoctorDto updateStaffDoctor(StaffDoctorDto dto, Long staffId) {
        StaffDoctor existingStaff = staffDoctorRepo.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Doctor not found with ID: " + staffId));


        existingStaff.setFirstName(dto.getFirstName());
        existingStaff.setLastName(dto.getLastName());
        existingStaff.setStaffType(dto.getStaffType());
        existingStaff.setSpecialization(dto.getSpecialization());

        if (!existingStaff.getDepartment().getDepartmentId().equals(dto.getDepartmentId())) {
            Department newDepartment = departmentRepo.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getDepartmentId()));
            existingStaff.setDepartment(newDepartment);
        }

        if (!existingStaff.getContactNumber().equals(dto.getContactNumber())) {
            if (staffDoctorRepo.findByContactNumber(dto.getContactNumber()).isPresent()) {
                throw new DuplicateResourceException("Another staff member already uses this contact number: " + dto.getContactNumber());
            }
            existingStaff.setContactNumber(dto.getContactNumber());
        }

        StaffDoctor updatedStaff = staffDoctorRepo.save(existingStaff);

        User user = userRepo.findByStaffDoctor_StaffId(staffId).orElse(new User());

        return StaffDoctorMapper.mapToStaffDoctorDto(updatedStaff);
    }

    @Override
    @Transactional
    public void deleteStaffDoctor(Long staffId) {
        StaffDoctor staffDoctor = staffDoctorRepo.findById(staffId)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Doctor not found with ID: " + staffId));

        userRepo.findByStaffDoctor_StaffId(staffId).ifPresent(user -> {
            user.setStaffDoctor(null);
            user.setRole(Role.USER);
            userRepo.save(user);
        });

        staffDoctorRepo.delete(staffDoctor);
    }
}
