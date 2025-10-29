package com.healthtracker.service;

import com.healthtracker.dto.TestResultDTO;
import com.healthtracker.model.Checkup;
import com.healthtracker.model.TestResult;
import com.healthtracker.repository.CheckupRepository;
import com.healthtracker.repository.TestResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TestResultService {

    @Autowired
    private TestResultRepository testResultRepository;

    @Autowired
    private CheckupRepository checkupRepository;

    public TestResultDTO createTestResult(TestResultDTO testResultDTO) {
        Checkup checkup = checkupRepository.findById(testResultDTO.getCheckupId())
                .orElseThrow(() -> new RuntimeException("Checkup not found with id: " + testResultDTO.getCheckupId()));

        TestResult testResult = new TestResult();
        testResult.setCheckup(checkup);
        testResult.setTestName(testResultDTO.getTestName());
        testResult.setResultValue(testResultDTO.getResultValue());
        testResult.setNormalRange(testResultDTO.getNormalRange());
        testResult.setRemarks(testResultDTO.getRemarks());

        TestResult savedTestResult = testResultRepository.save(testResult);
        return convertToDTO(savedTestResult);
    }

    public List<TestResultDTO> getTestResultsByCheckupId(Long checkupId) {
        return testResultRepository.findByCheckupCheckupId(checkupId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<TestResultDTO> getTestResultsByUserAndTestName(Long userId, String testName) {
        return testResultRepository.findTestResultsByUserAndTestName(userId, testName).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public TestResultDTO updateTestResult(Long testId, TestResultDTO testResultDTO) {
        TestResult testResult = testResultRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test result not found with id: " + testId));

        testResult.setTestName(testResultDTO.getTestName());
        testResult.setResultValue(testResultDTO.getResultValue());
        testResult.setNormalRange(testResultDTO.getNormalRange());
        testResult.setRemarks(testResultDTO.getRemarks());

        TestResult updatedTestResult = testResultRepository.save(testResult);
        return convertToDTO(updatedTestResult);
    }

    public void deleteTestResult(Long testId) {
        if (!testResultRepository.existsById(testId)) {
            throw new RuntimeException("Test result not found with id: " + testId);
        }
        testResultRepository.deleteById(testId);
    }

    private TestResultDTO convertToDTO(TestResult testResult) {
        TestResultDTO dto = new TestResultDTO();
        dto.setTestId(testResult.getTestId());
        dto.setCheckupId(testResult.getCheckup().getCheckupId());
        dto.setTestName(testResult.getTestName());
        dto.setResultValue(testResult.getResultValue());
        dto.setNormalRange(testResult.getNormalRange());
        dto.setRemarks(testResult.getRemarks());
        return dto;
    }
}

