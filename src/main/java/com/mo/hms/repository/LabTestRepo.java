package com.mo.hms.repository;

import com.mo.hms.entity.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestRepo extends JpaRepository<LabTest , Long> {
    boolean existsByTestNameIgnoreCase(String testName);


    List<LabTest> findByPerformingDepartment_DepartmentId(Long departmentId);
}
