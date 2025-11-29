package com.mo.hms.entity;

import com.mo.hms.enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="PatientID")
    private Long patientId;

    @Column(nullable = false, length = 50 , name = "FirstName")
    private String firstName;

    @Column(nullable = false, length = 50 , name = "LastName")
    private String lastName;

    @Column(nullable = false , name ="DateOfBirth")
    private LocalDate dateOfBirth;
    @Enumerated(EnumType.STRING)
    @Column(name="Gender")
    private Gender gender;

    @Column(nullable = false , length = 100 , name = "Address")
    public String address;
    @Column(nullable = false , length = 20 , name = "ContactNumber" , unique = true)
    public String contactNumber;
    @Column(name = "EmergencyContactNumber")
    private String emergencyContactNumber;
    @Column(name = "EmergencyContactName")
    private String emergencyContactName;
    @OneToMany(mappedBy = "patient")
    private List<MedicalRecordEncounter> records;

    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments;



    @OneToMany(mappedBy = "patient")
    private List<Billing> bills;


    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private User user;
}
