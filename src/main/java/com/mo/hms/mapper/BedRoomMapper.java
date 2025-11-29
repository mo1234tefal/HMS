package com.mo.hms.mapper;

import com.mo.hms.dto.BedRoomDto;
import com.mo.hms.entity.BedRoom;
import com.mo.hms.entity.Department;

public class BedRoomMapper {


    public static BedRoomDto mapToBedRoomDto(BedRoom bedRoom) {
        if (bedRoom == null) return null;

        return new BedRoomDto(
                bedRoom.getBedId(),
                bedRoom.getRoomNumber(),
                bedRoom.getStatus(),
                bedRoom.getDepartment() != null ? bedRoom.getDepartment().getDepartmentId() : null,
                bedRoom.getDepartment() != null ? bedRoom.getDepartment().getDepartmentName() : null
        );
    }


    public static BedRoom mapToBedRoom(BedRoomDto dto, Department department) {
        BedRoom bedRoom = new BedRoom();
        bedRoom.setRoomNumber(dto.getRoomNumber());
        bedRoom.setStatus(dto.getStatus());
        bedRoom.setDepartment(department);
        return bedRoom;
    }


    public static void updateBedRoomFromDto(BedRoomDto dto, BedRoom bedRoom, Department department) {
        if (dto.getRoomNumber() != null) {
            bedRoom.setRoomNumber(dto.getRoomNumber());
        }
        if (dto.getStatus() != null) {
            bedRoom.setStatus(dto.getStatus());
        }
        bedRoom.setDepartment(department);
    }
}
