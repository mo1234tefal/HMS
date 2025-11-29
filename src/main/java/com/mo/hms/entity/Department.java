package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "Department")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DepartmentID")
    private Long departmentId;

    @Column(nullable = false, unique = true, length = 100 , name="DepartmentName")
    private String departmentName;

    @Column(name = "Location")
    private String location;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "head_of_department_id", unique = true)
    private StaffDoctor headOfDepartment;


    @OneToMany(mappedBy = "department")
    private List<StaffDoctor> staffMembers;


    @OneToMany(mappedBy = "department")
    private List<BedRoom> managedBeds;


    @OneToMany(mappedBy = "performingDepartment")
    private List<LabTest> managedTests;
}
