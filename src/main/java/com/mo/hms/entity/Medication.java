package com.mo.hms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "Medication")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medication implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MedicationID")
    private Long medicationId;

    @Column(nullable = false, unique = true, length = 100, name="Name")
    private String name;

    @Column(nullable = false, precision = 10, scale = 2 , name="UnitCost")
    private BigDecimal unitCost;

    @Column(nullable = false , name = "StockQuantity")
    private Integer stockQuantity;
}
