package com.mo.hms.repository;

import com.mo.hms.entity.Patient;
import com.mo.hms.entity.User;
import com.mo.hms.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User , Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPatient_PatientId(Long patientId);

    Optional<User> findByStaffDoctor_StaffId(Long staffId);

    User findByRole(Role role);
}
