package com.healthtracker.controller;

import com.healthtracker.dto.HealthReportDTO;
import com.healthtracker.model.Report;
import com.healthtracker.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/user/{id}")
    public ResponseEntity<HealthReportDTO> generateHealthReport(@PathVariable("id") Long userId) {
        try {
            HealthReportDTO report = reportService.generateHealthReport(userId);
            return new ResponseEntity<>(report, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/alerts")
    public ResponseEntity<List<String>> getUpcomingCheckupAlerts() {
        try {
            List<String> alerts = reportService.getUpcomingCheckupAlerts();
            return new ResponseEntity<>(alerts, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/history/user/{id}")
    public ResponseEntity<List<Report>> getReportHistory(@PathVariable("id") Long userId) {
        try {
            List<Report> reports = reportService.getAllReportsByUser(userId);
            return new ResponseEntity<>(reports, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Report>> getAllReports() {
        try {
            List<Report> reports = reportService.getAllReports();
            return new ResponseEntity<>(reports, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
