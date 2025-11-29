package com.mo.hms.mapper;

import com.mo.hms.dto.BillingDto;
import com.mo.hms.entity.Billing;

public class BillingMapper {


    public static BillingDto mapToBillingDto(Billing billing) {
        if (billing == null) return null;

        return new BillingDto(
                billing.getBillId(),
                billing.getBillDate(),
                billing.getTotalAmount(),
                billing.getPatient() != null ? billing.getPatient().getPatientId() : null,
                billing.getEncounter() != null ? billing.getEncounter().getRecordId() : null
        );
    }
}