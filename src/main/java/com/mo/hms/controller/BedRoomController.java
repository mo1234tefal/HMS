package com.mo.hms.controller;

import com.mo.hms.dto.BedRoomDto;
import com.mo.hms.enums.BedStatus;
import com.mo.hms.service.BedRoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beds")
@RequiredArgsConstructor
public class BedRoomController {

    private final BedRoomService bedRoomService;


    @PostMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<BedRoomDto> createBedRoom(@Valid @RequestBody BedRoomDto dto) {
        BedRoomDto createdBed = bedRoomService.createBedRoom(dto);
        return new ResponseEntity<>(createdBed, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<BedRoomDto> getBedRoomById(@PathVariable("id") Long bedId) {
        BedRoomDto bedRoomDto = bedRoomService.getBedRoomById(bedId);
        return ResponseEntity.ok(bedRoomDto);
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<BedRoomDto>> getAllBedRooms() {
        List<BedRoomDto> bedRooms = bedRoomService.getAllBedRooms();
        return ResponseEntity.ok(bedRooms);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<BedRoomDto> updateBedRoom(
            @PathVariable("id") Long bedId,
            @Valid @RequestBody BedRoomDto dto) {
        BedRoomDto updatedBed = bedRoomService.updateBedRoom(bedId, dto);
        return ResponseEntity.ok(updatedBed);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Void> deleteBedRoom(@PathVariable("id") Long bedId) {
        bedRoomService.deleteBedRoom(bedId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/department/{departmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<BedRoomDto>> getBedsByDepartment(@PathVariable("departmentId") Long departmentId) {
        List<BedRoomDto> beds = bedRoomService.getBedsByDepartment(departmentId);
        return ResponseEntity.ok(beds);
    }


    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<BedRoomDto>> getBedsByStatus(@PathVariable("status") String status) {
        try {
            BedStatus bedStatus = BedStatus.valueOf(status.toUpperCase());
            List<BedRoomDto> beds = bedRoomService.getBedsByStatus(bedStatus);
            return ResponseEntity.ok(beds);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
