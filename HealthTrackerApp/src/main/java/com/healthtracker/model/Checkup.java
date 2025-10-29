package com.healthtracker.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "checkups")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Checkup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "checkup_id")
    private Long checkupId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @NotNull(message = "Checkup date is required")
    @PastOrPresent(message = "Checkup date cannot be in the future")
    @Column(name = "checkup_date", nullable = false)
    private LocalDate checkupDate;

    @Size(max = 50, message = "Doctor name must not exceed 50 characters")
    @Column(name = "doctor_name", length = 50)
    private String doctorName;

    @Size(max = 50, message = "Clinic name must not exceed 50 characters")
    @Column(name = "clinic_name", length = 50)
    private String clinicName;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "checkup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestResult> testResults = new ArrayList<>();
}

