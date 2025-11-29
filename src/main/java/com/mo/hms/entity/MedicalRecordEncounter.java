package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Medical_Record_Encounter")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordEncounter implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RecordID")
    private Long recordId;

    @Column(name = "AdmissionDate")
    private LocalDateTime admissionDate;


    @Column(columnDefinition = "TEXT" , name = "Notes")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PatientID", nullable = false)
    private Patient patient;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DoctorID", nullable = false)
    private StaffDoctor doctor;



    @OneToMany(mappedBy = "encounter")
    private List<Prescription> prescriptions;


    @OneToMany(mappedBy = "encounter")
    private List<TestResult> testResults;


    @OneToMany(mappedBy = "encounter")
    private List<Billing> bills;
}
