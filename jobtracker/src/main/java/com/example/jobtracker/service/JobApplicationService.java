package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;

import java.util.List;

public interface JobApplicationService {

    JobApplicationResponse createJobApplication(
            JobApplicationRequest request);

    JobApplicationResponse getJobApplicationById(Long id);

    List<JobApplicationResponse> getAllJobApplications();

    JobApplicationResponse updateJobApplication(
            Long id, JobApplicationRequest request);

    void deleteJobApplication(Long id);
}