package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthReportDTO {
    private UserDTO user;
    private int totalCheckups;
    private List<CheckupDTO> recentCheckups;
    private Map<String, List<TestResultDTO>> testTrends;
    private List<String> alerts;
}

