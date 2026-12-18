package com.example.jobtracker.repository;

import com.example.jobtracker.entity.ApplicationStatusHistory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationStatusHistoryRepository
        extends JpaRepository<ApplicationStatusHistory, Long> {

    List<ApplicationStatusHistory>
    findByJobApplication_IdOrderByChangedAtDesc(Long jobApplicationId);

    void deleteByJobApplication_Id(Long jobApplicationId);

}

