package com.mo.hms.service;
import com.mo.hms.dto.BedRoomDto;
import com.mo.hms.entity.BedRoom;
import com.mo.hms.entity.Department;
import com.mo.hms.enums.BedStatus;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.exception.ValidationException;
import com.mo.hms.mapper.BedRoomMapper;
import com.mo.hms.repository.BedRoomRepo;
import com.mo.hms.repository.DepartmentRepo;
import com.mo.hms.service.BedRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BedRoomServiceImpl implements BedRoomService {

    private final BedRoomRepo bedRoomRepo;
    private final DepartmentRepo departmentRepo;

    @Override
    @Transactional
    public BedRoomDto createBedRoom(BedRoomDto dto) {
        Department department = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getDepartmentId()));

        if (bedRoomRepo.findByRoomNumberAndDepartment_DepartmentId(dto.getRoomNumber(), dto.getDepartmentId()).isPresent()) {
            try {
                throw new ValidationException("A bed already exists with room number '" + dto.getRoomNumber() + "' in department ID " + dto.getDepartmentId());
            } catch (ValidationException e) {
                throw new RuntimeException(e);
            }
        }

        BedRoom bedRoom = BedRoomMapper.mapToBedRoom(dto, department);
        BedRoom savedBedRoom = bedRoomRepo.save(bedRoom);

        return BedRoomMapper.mapToBedRoomDto(savedBedRoom);
    }

    @Override
    public BedRoomDto getBedRoomById(Long bedId) {
        BedRoom bedRoom = bedRoomRepo.findById(bedId)
                .orElseThrow(() -> new ResourceNotFoundException("Bed/Room not found with ID: " + bedId));
        return BedRoomMapper.mapToBedRoomDto(bedRoom);
    }

    @Override
    public List<BedRoomDto> getAllBedRooms() {
        return bedRoomRepo.findAll().stream()
                .map(BedRoomMapper::mapToBedRoomDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BedRoomDto updateBedRoom(Long bedId, BedRoomDto dto) {
        BedRoom existingBedRoom = bedRoomRepo.findById(bedId)
                .orElseThrow(() -> new ResourceNotFoundException("Bed/Room not found with ID: " + bedId));

        Department department = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + dto.getDepartmentId()));

        if (!existingBedRoom.getRoomNumber().equals(dto.getRoomNumber()) ||
                !existingBedRoom.getDepartment().getDepartmentId().equals(dto.getDepartmentId())) {

            if (bedRoomRepo.findByRoomNumberAndDepartment_DepartmentId(dto.getRoomNumber(), dto.getDepartmentId()).isPresent()) {
                try {
                    throw new ValidationException("A bed already exists with room number '" + dto.getRoomNumber() + "' in department ID " + dto.getDepartmentId());
                } catch (ValidationException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        BedRoomMapper.updateBedRoomFromDto(dto, existingBedRoom, department);
        BedRoom updatedBedRoom = bedRoomRepo.save(existingBedRoom);

        return BedRoomMapper.mapToBedRoomDto(updatedBedRoom);
    }

    @Override
    @Transactional
    public void deleteBedRoom(Long bedId) {
        if (!bedRoomRepo.existsById(bedId)) {
            throw new ResourceNotFoundException("Bed/Room not found with ID: " + bedId);
        }
        bedRoomRepo.deleteById(bedId);
    }

    @Override
    public List<BedRoomDto> getBedsByDepartment(Long departmentId) {

        return bedRoomRepo.findByDepartment_DepartmentId(departmentId).stream()
                .map(BedRoomMapper::mapToBedRoomDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BedRoomDto> getBedsByStatus(BedStatus status) {
        return bedRoomRepo.findByStatus(status).stream()
                .map(BedRoomMapper::mapToBedRoomDto)
                .collect(Collectors.toList());
    }
}
