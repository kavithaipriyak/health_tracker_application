package com.healthtracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Integer reportId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "generated_date", nullable = false)
    private LocalDateTime generatedDate;
    
    @Column(name = "total_checkups")
    private Integer totalCheckups;
    
    @Column(name = "last_checkup_date")
    private String lastCheckupDate;
    
    @Column(name = "total_tests")
    private Integer totalTests;
    
    @Column(name = "alerts", columnDefinition = "TEXT")
    private String alerts;
    
    @Column(name = "summary", columnDefinition = "TEXT")
    private String summary;
    
    @PrePersist
    protected void onCreate() {
        generatedDate = LocalDateTime.now();
    }
}

