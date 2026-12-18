package com.example.jobtracker.repository;

import com.example.jobtracker.entity.ApplicationStatus;
import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.entity.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    long count();

    long countByStatus(ApplicationStatus status);

    long countByJobType(JobType jobType);

    List<JobApplication> findTop5ByOrderByCreatedAtDesc();

}
