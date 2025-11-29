package com.mo.hms.service;

import com.mo.hms.dto.PrescriptionDto;

import java.util.List;

public interface PrescriptionService {

    PrescriptionDto createPrescription(PrescriptionDto prescriptionDto);
    PrescriptionDto getPrescriptionById(Long id);
    List<PrescriptionDto> getPrescriptionsByEncounterId(Long encounterId);

    PrescriptionDto updatePrescription(Long id, PrescriptionDto prescriptionDto);

    void deletePrescription(Long id);
}
