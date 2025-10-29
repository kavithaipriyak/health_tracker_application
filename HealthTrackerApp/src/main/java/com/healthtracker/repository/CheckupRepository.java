package com.healthtracker.repository;

import com.healthtracker.model.Checkup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CheckupRepository extends JpaRepository<Checkup, Long> {
    
    List<Checkup> findByUserUserId(Long userId);
    
    List<Checkup> findByUserUserIdOrderByCheckupDateDesc(Long userId);
    
    @Query("SELECT c FROM Checkup c WHERE c.user.userId = :userId AND c.checkupDate BETWEEN :startDate AND :endDate")
    List<Checkup> findCheckupsByUserAndDateRange(
        @Param("userId") Long userId, 
        @Param("startDate") LocalDate startDate, 
        @Param("endDate") LocalDate endDate
    );
}

