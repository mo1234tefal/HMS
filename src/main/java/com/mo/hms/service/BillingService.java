package com.mo.hms.service;

import com.mo.hms.dto.BillDetailsDto;
import com.mo.hms.dto.BillingDto;

import java.util.List;

public interface BillingService {

    BillingDto generateBillForEncounter(Long encounterId);

    List<BillingDto> getAllBills();

    BillingDto getBillById(Long billId);

    List<BillingDto> getBillsByPatient(Long patientId);

}
