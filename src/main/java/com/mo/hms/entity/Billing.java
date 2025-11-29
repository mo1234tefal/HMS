package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Billing")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Billing implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BillID")
    private Long billId;

    @Column(nullable = false , name = "BillDate")
    private LocalDate billDate;

    @Column(nullable = false, precision = 10, scale = 2 , name = "TotalAmount")
    private BigDecimal totalAmount;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PatientID", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RecordID")
    private MedicalRecordEncounter encounter;
}
