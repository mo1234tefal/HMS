package com.mo.hms.service;
import com.mo.hms.dto.BillDetailsDto;
import com.mo.hms.dto.BillingDto;
import com.mo.hms.entity.*;
import com.mo.hms.exception.ResourceNotFoundException;
import com.mo.hms.mapper.BillingMapper;
import com.mo.hms.repository.*;
import com.mo.hms.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BillingServiceImpl implements BillingService {

    private final BillingRepo billingRepo;
    private final MedicalRecordEncounterRepo encounterRepo;
    private final PatientRepo patientRepo;


    private static final BigDecimal DOCTOR_SERVICE_FEE = new BigDecimal("100.00");

    private static final int DEFAULT_MEDICATION_QUANTITY = 30;


    private List<BillDetailsDto> calculateBillLineItems(MedicalRecordEncounter encounter) {
        List<BillDetailsDto> lineItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        lineItems.add(new BillDetailsDto(
                "Doctor/Consultation Service Fee",
                DOCTOR_SERVICE_FEE,
                "SERVICE_FEE",
                encounter.getRecordId()
        ));
        totalAmount = totalAmount.add(DOCTOR_SERVICE_FEE);

        for (TestResult result : encounter.getTestResults()) {
            LabTest test = result.getLabTest();
            BigDecimal testPrice = test.getPrice();
            lineItems.add(new BillDetailsDto(
                    "Lab Test: " + test.getTestName(),
                    testPrice,
                    "LAB_TEST",
                    test.getTestId()
            ));
            totalAmount = totalAmount.add(testPrice);
        }

        for (Prescription prescription : encounter.getPrescriptions()) {
            Medication medication = prescription.getMedication();
            BigDecimal unitCost = medication.getUnitCost();
            BigDecimal cost = unitCost.multiply(new BigDecimal(DEFAULT_MEDICATION_QUANTITY));

            lineItems.add(new BillDetailsDto(
                    "Medication: " + medication.getName() + " (Dosage: " + prescription.getDosage() + ")",
                    cost,
                    "MEDICATION",
                    prescription.getId()
            ));
            totalAmount = totalAmount.add(cost);
        }
        lineItems.add(new BillDetailsDto("TOTAL_SUMMARY", totalAmount, "TOTAL", null));
        return lineItems;
    }

    @Override
    @Transactional
    public BillingDto generateBillForEncounter(Long encounterId) {
        MedicalRecordEncounter encounter = encounterRepo.findById(encounterId)
                .orElseThrow(() -> new ResourceNotFoundException("Medical Record Encounter not found with ID: " + encounterId));

        if (billingRepo.findByEncounter_RecordId(encounterId).isPresent()) {
            throw new IllegalArgumentException("A bill already exists for Encounter ID: " + encounterId);
        }


        List<BillDetailsDto> details = calculateBillLineItems(encounter);
        BigDecimal totalAmount = details.stream()
                .filter(d -> "TOTAL".equals(d.getType()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Bill calculation failed to produce a total."))
                .getAmount();


        Billing newBill = new Billing();
        newBill.setBillDate(LocalDate.now());
        newBill.setTotalAmount(totalAmount);
        newBill.setEncounter(encounter);
        newBill.setPatient(encounter.getPatient());

        Billing savedBill = billingRepo.save(newBill);

        return BillingMapper.mapToBillingDto(savedBill);
    }

    @Override
    public List<BillingDto> getAllBills() {
        return billingRepo.findAll().stream()
                .map(BillingMapper::mapToBillingDto)
                .collect(Collectors.toList());
    }

    @Override
    public BillingDto getBillById(Long billId) {
        Billing bill = billingRepo.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Billing record not found with ID: " + billId));
        return BillingMapper.mapToBillingDto(bill);
    }

    @Override
    public List<BillingDto> getBillsByPatient(Long patientId) {
        patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));

        return billingRepo.findByPatient_PatientId(patientId).stream()
                .map(BillingMapper::mapToBillingDto)
                .collect(Collectors.toList());
    }
}