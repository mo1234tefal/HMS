package com.mo.hms.entity;

import com.mo.hms.enums.BedStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "Bed_Room")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BedRoom implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BedID")
    private Long bedId;

    @Column(nullable = false, length = 10 , name = "RoomNumber")
    private String roomNumber;


    @Column(nullable = false, length = 20 , name ="Status")
    @Enumerated(EnumType.STRING)
    private BedStatus status;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DepartmentID", nullable = false)
    private Department department;

}
