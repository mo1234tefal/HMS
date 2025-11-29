package com.mo.hms.service;

import com.mo.hms.dto.BedRoomDto;
import com.mo.hms.enums.BedStatus;

import java.util.List;

public interface BedRoomService {

    BedRoomDto createBedRoom(BedRoomDto dto);

    BedRoomDto getBedRoomById(Long bedId);

    List<BedRoomDto> getAllBedRooms();

    BedRoomDto updateBedRoom(Long bedId, BedRoomDto dto);

    void deleteBedRoom(Long bedId);

    List<BedRoomDto> getBedsByDepartment(Long departmentId);

    List<BedRoomDto> getBedsByStatus(BedStatus status);
}
