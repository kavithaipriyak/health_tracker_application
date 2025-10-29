package com.healthtracker.repository;

import com.healthtracker.model.TestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    
    List<TestResult> findByCheckupCheckupId(Long checkupId);
    
    @Query("SELECT t FROM TestResult t WHERE t.checkup.user.userId = :userId AND t.testName = :testName ORDER BY t.checkup.checkupDate DESC")
    List<TestResult> findTestResultsByUserAndTestName(
        @Param("userId") Long userId, 
        @Param("testName") String testName
    );
}

