package com.healthtracker.service;

import com.healthtracker.dto.CheckupDTO;
import com.healthtracker.dto.HealthReportDTO;
import com.healthtracker.dto.TestResultDTO;
import com.healthtracker.dto.UserDTO;
import com.healthtracker.model.Checkup;
import com.healthtracker.model.Report;
import com.healthtracker.model.TestResult;
import com.healthtracker.model.User;
import com.healthtracker.repository.CheckupRepository;
import com.healthtracker.repository.ReportRepository;
import com.healthtracker.repository.TestResultRepository;
import com.healthtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ReportService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CheckupRepository checkupRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    @Autowired
    private ReportRepository reportRepository;

    @Transactional
    public HealthReportDTO generateHealthReport(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        HealthReportDTO report = new HealthReportDTO();

        // Set user info
        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(user.getUserId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());
        userDTO.setContactNo(user.getContactNo());
        userDTO.setJoinDate(user.getJoinDate());
        report.setUser(userDTO);

        // Get all checkups
        List<Checkup> checkups = checkupRepository.findByUserUserIdOrderByCheckupDateDesc(userId);
        report.setTotalCheckups(checkups.size());

        // Get recent checkups (last 5)
        List<CheckupDTO> recentCheckups = checkups.stream()
                .limit(5)
                .map(this::convertCheckupToDTO)
                .collect(Collectors.toList());
        report.setRecentCheckups(recentCheckups);

        // Get test trends
        Map<String, List<TestResultDTO>> testTrends = new HashMap<>();
        int totalTests = 0;
        for (Checkup checkup : checkups) {
            for (TestResult testResult : checkup.getTestResults()) {
                String testName = testResult.getTestName();
                testTrends.computeIfAbsent(testName, k -> new ArrayList<>())
                        .add(convertTestResultToDTO(testResult));
                totalTests++;
            }
        }
        report.setTestTrends(testTrends);

        // Generate alerts
        List<String> alerts = generateAlerts(checkups);
        report.setAlerts(alerts);

        // Save report to database
        saveReportToDatabase(user, checkups, totalTests, alerts);

        return report;
    }

    @Transactional
    public Report saveReportToDatabase(User user, List<Checkup> checkups, int totalTests, List<String> alerts) {
        Report report = new Report();
        report.setUser(user);
        report.setTotalCheckups(checkups.size());
        report.setTotalTests(totalTests);

        // Get last checkup date
        if (!checkups.isEmpty()) {
            report.setLastCheckupDate(checkups.get(0).getCheckupDate().toString());
        } else {
            report.setLastCheckupDate("No checkups");
        }

        // Save alerts as comma-separated string
        report.setAlerts(String.join("; ", alerts));

        // Create summary
        String summary = String.format("Total Checkups: %d, Total Tests: %d", checkups.size(), totalTests);
        report.setSummary(summary);

        return reportRepository.save(report);
    }

    public List<Report> getAllReportsByUser(Long userId) {
        return reportRepository.findByUserUserIdOrderByGeneratedDateDesc(userId.intValue());
    }

    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    public List<String> getUpcomingCheckupAlerts() {
        List<String> alerts = new ArrayList<>();
        List<User> users = userRepository.findAll();

        for (User user : users) {
            List<Checkup> checkups = checkupRepository.findByUserUserIdOrderByCheckupDateDesc(user.getUserId());
            if (!checkups.isEmpty()) {
                Checkup lastCheckup = checkups.get(0);
                LocalDate lastCheckupDate = lastCheckup.getCheckupDate();
                LocalDate today = LocalDate.now();
                long daysSinceLastCheckup = java.time.temporal.ChronoUnit.DAYS.between(lastCheckupDate, today);

                if (daysSinceLastCheckup > 180) { // 6 months
                    alerts.add("User " + user.getName() + " (ID: " + user.getUserId() +
                            ") - Last checkup was " + daysSinceLastCheckup + " days ago. Checkup recommended.");
                }
            } else {
                alerts.add("User " + user.getName() + " (ID: " + user.getUserId() +
                        ") - No checkups recorded. Initial checkup recommended.");
            }
        }

        return alerts;
    }

    private List<String> generateAlerts(List<Checkup> checkups) {
        List<String> alerts = new ArrayList<>();

        if (checkups.isEmpty()) {
            alerts.add("No checkups recorded. Please schedule your first health checkup.");
            return alerts;
        }

        Checkup lastCheckup = checkups.get(0);
        LocalDate lastCheckupDate = lastCheckup.getCheckupDate();
        LocalDate today = LocalDate.now();
        long daysSinceLastCheckup = java.time.temporal.ChronoUnit.DAYS.between(lastCheckupDate, today);

        if (daysSinceLastCheckup > 180) {
            alerts.add("It's been " + daysSinceLastCheckup
                    + " days since your last checkup. Consider scheduling a new one.");
        } else if (daysSinceLastCheckup > 90) {
            alerts.add("Your last checkup was " + daysSinceLastCheckup + " days ago. A checkup may be due soon.");
        }

        return alerts;
    }

    private CheckupDTO convertCheckupToDTO(Checkup checkup) {
        CheckupDTO dto = new CheckupDTO();
        dto.setCheckupId(checkup.getCheckupId());
        dto.setUserId(checkup.getUser().getUserId());
        dto.setCheckupDate(checkup.getCheckupDate());
        dto.setDoctorName(checkup.getDoctorName());
        dto.setClinicName(checkup.getClinicName());
        dto.setNotes(checkup.getNotes());

        List<TestResultDTO> testResults = checkup.getTestResults().stream()
                .map(this::convertTestResultToDTO)
                .collect(Collectors.toList());
        dto.setTestResults(testResults);

        return dto;
    }

    private TestResultDTO convertTestResultToDTO(TestResult testResult) {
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
