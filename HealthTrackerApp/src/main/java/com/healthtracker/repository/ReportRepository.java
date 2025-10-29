package com.healthtracker.repository;

import com.healthtracker.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Integer> {
    
    // Find all reports for a specific user
    List<Report> findByUserUserIdOrderByGeneratedDateDesc(Integer userId);
    
    // Find reports by user ID
    List<Report> findByUserUserId(Integer userId);
}

