package com.healthtracker.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "test_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private Long testId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "checkup_id", nullable = false)
    @JsonIgnore
    private Checkup checkup;

    @NotBlank(message = "Test name is required")
    @Size(max = 50, message = "Test name must not exceed 50 characters")
    @Column(name = "test_name", nullable = false, length = 50)
    private String testName;

    @NotBlank(message = "Result value is required")
    @Size(max = 50, message = "Result value must not exceed 50 characters")
    @Column(name = "result_value", nullable = false, length = 50)
    private String resultValue;

    @Size(max = 50, message = "Normal range must not exceed 50 characters")
    @Column(name = "normal_range", length = 50)
    private String normalRange;

    @Size(max = 100, message = "Remarks must not exceed 100 characters")
    @Column(name = "remarks", length = 100)
    private String remarks;
}

