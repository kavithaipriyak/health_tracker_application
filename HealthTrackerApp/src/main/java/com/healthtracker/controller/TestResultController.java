package com.healthtracker.controller;

import com.healthtracker.dto.TestResultDTO;
import com.healthtracker.service.TestResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testresults")
@CrossOrigin(origins = "*")
public class TestResultController {

    @Autowired
    private TestResultService testResultService;

    @PostMapping
    public ResponseEntity<TestResultDTO> createTestResult(@RequestBody TestResultDTO testResultDTO) {
        try {
            TestResultDTO createdTestResult = testResultService.createTestResult(testResultDTO);
            return new ResponseEntity<>(createdTestResult, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/checkup/{id}")
    public ResponseEntity<List<TestResultDTO>> getTestResultsByCheckupId(@PathVariable("id") Long checkupId) {
        try {
            List<TestResultDTO> testResults = testResultService.getTestResultsByCheckupId(checkupId);
            return new ResponseEntity<>(testResults, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/user/{userId}/test/{testName}")
    public ResponseEntity<List<TestResultDTO>> getTestResultsByUserAndTestName(
            @PathVariable("userId") Long userId,
            @PathVariable("testName") String testName) {
        try {
            List<TestResultDTO> testResults = testResultService.getTestResultsByUserAndTestName(userId, testName);
            return new ResponseEntity<>(testResults, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TestResultDTO> updateTestResult(@PathVariable("id") Long testId, @RequestBody TestResultDTO testResultDTO) {
        try {
            TestResultDTO updatedTestResult = testResultService.updateTestResult(testId, testResultDTO);
            return new ResponseEntity<>(updatedTestResult, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteTestResult(@PathVariable("id") Long testId) {
        try {
            testResultService.deleteTestResult(testId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

