package com.mo.hms.controller;

import com.mo.hms.dto.BillingDto;
import com.mo.hms.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;


    @PostMapping("/generate/{encounterId}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<BillingDto> generateBillForEncounter(@PathVariable Long encounterId) {
        // The service handles checking for existence, calculation, and persistence.
        BillingDto generatedBill = billingService.generateBillForEncounter(encounterId);
        return new ResponseEntity<>(generatedBill, HttpStatus.CREATED);
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN')") // Only Admin/Staff can see ALL bills
    public ResponseEntity<List<BillingDto>> getAllBills() {
        List<BillingDto> bills = billingService.getAllBills();
        return ResponseEntity.ok(bills);
    }


    @GetMapping("/{billId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<BillingDto> getBillById(@PathVariable Long billId) {
        BillingDto bill = billingService.getBillById(billId);
        return ResponseEntity.ok(bill);
    }


    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PATIENT')") // Patient to see their own, Admin/Staff to see any
    public ResponseEntity<List<BillingDto>> getBillsByPatient(@PathVariable Long patientId) {
        List<BillingDto> bills = billingService.getBillsByPatient(patientId);
        return ResponseEntity.ok(bills);
    }
}
