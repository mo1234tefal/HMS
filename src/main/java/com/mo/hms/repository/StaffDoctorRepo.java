package com.mo.hms.repository;

import com.mo.hms.entity.StaffDoctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaffDoctorRepo extends JpaRepository<StaffDoctor, Long> {
    Optional<StaffDoctor> findByContactNumber(String contactNumber);
    Optional<StaffDoctor> findByDepartment_DepartmentId(Long departmentId);
}
