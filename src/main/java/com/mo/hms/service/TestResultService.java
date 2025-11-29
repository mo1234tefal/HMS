package com.mo.hms.service;

import com.mo.hms.dto.TestResultDto;

import java.util.List;

public interface TestResultService {

    TestResultDto recordTestResult(TestResultDto testResultDto);
    TestResultDto getTestResultById(Long resultId);
    List<TestResultDto> getTestResultsByPatientId(Long patientId);
    TestResultDto updateTestResult(Long resultId, TestResultDto testResultDto);
    void deleteTestResult(Long resultId);
}
