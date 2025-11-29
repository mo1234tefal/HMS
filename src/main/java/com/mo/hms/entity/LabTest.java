package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "LabTest")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LabTest implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TestID")
    private Long testId;

    @Column(nullable = false, unique = true, length = 100 , name = "TestName")
    private String testName;

    @Column(nullable = false, precision = 10, scale = 2 , name = "Price")
    private BigDecimal price;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PerformingDepartmentID", nullable = false)
    private Department performingDepartment;


    @OneToMany(mappedBy = "labTest")
    private List<TestResult> results;
}