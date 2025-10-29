package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CheckupDTO {
    private Long checkupId;
    private Long userId;
    private LocalDate checkupDate;
    private String doctorName;
    private String clinicName;
    private String notes;
    private List<TestResultDTO> testResults;
}

