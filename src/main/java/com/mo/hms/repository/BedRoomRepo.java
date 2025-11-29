package com.mo.hms.repository;

import com.mo.hms.entity.BedRoom;
import com.mo.hms.enums.BedStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BedRoomRepo extends JpaRepository<BedRoom , Long> {
    List<BedRoom> findByDepartment_DepartmentId(Long departmentId);

    List<BedRoom> findByStatus(BedStatus status);

    Optional<BedRoom> findByRoomNumberAndDepartment_DepartmentId(String roomNumber, Long departmentId);
}
