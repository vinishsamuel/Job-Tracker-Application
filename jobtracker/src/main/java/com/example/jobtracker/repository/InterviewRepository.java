package com.example.jobtracker.repository;

import com.example.jobtracker.entity.Interview;
import com.example.jobtracker.entity.InterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface InterviewRepository
        extends JpaRepository<Interview, Long> {

    List<Interview> findByJobApplication_IdOrderByInterviewDateTimeAsc(
            Long jobApplicationId
    );

    List<Interview> findByStatusAndInterviewDateTimeAfterOrderByInterviewDateTimeAsc(
            InterviewStatus status,
            LocalDateTime currentDateTime
    );

    void deleteByJobApplication_Id(Long jobApplicationId);
}

