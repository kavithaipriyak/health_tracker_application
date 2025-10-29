package com.healthtracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResultDTO {
    private Long testId;
    private Long checkupId;
    private String testName;
    private String resultValue;
    private String normalRange;
    private String remarks;
}

