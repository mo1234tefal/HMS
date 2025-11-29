package com.mo.hms.entity;

import com.mo.hms.enums.StaffType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Staff_Doctor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaffDoctor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    @Column( name = "StaffID")
    private Long staffId;

    @Column(nullable = false, length = 50 , name = "StaffType")
    @Enumerated(EnumType.STRING)
    private StaffType staffType;

    @Column(nullable = false, length = 50 , name="FirstName")
    private String firstName;

    @Column(nullable = false, length = 50, name ="LastName")
    private String lastName;

    @Column(name = "Specialization")
    private String specialization;

    @Column(nullable = false , unique = true , name = "ContactNumber")
    private String contactNumber;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DepartmentID", nullable = false)
    private Department department;


    @OneToMany(mappedBy = "doctor")
    private List<Appointment> scheduledAppointments;


    @OneToMany(mappedBy = "doctor")
    private List<MedicalRecordEncounter> records;



    @OneToMany(mappedBy = "interpretingDoctor")
    private List<TestResult> interpretedResults;


    @OneToOne(mappedBy = "staffDoctor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private User user;
}
