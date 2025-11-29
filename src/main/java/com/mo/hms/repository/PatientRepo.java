package com.mo.hms.repository;

import com.mo.hms.entity.Patient;
import com.mo.hms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepo extends JpaRepository<Patient , Long> {
    Optional<Patient> findByContactNumber(String contactNumber);

    Optional<User> findByUser(User user);
}
