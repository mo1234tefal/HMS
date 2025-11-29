package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "TestResult")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResult implements Serializable {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ResultID")
    private Long id;

    @Column(columnDefinition = "TEXT" , name = "ResultValue")
    private String resultValue;

    @Column(nullable = false , name = "ResultDate")
    private LocalDateTime resultDate;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "record_id", nullable = false)
    private MedicalRecordEncounter encounter;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id", nullable = false)
    private LabTest labTest;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InterpretingDoctorID")
    private StaffDoctor interpretingDoctor;
}
