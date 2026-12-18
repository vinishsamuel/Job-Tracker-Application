package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.ApplicationStatusHistoryResponse;
import com.example.jobtracker.dto.ApplicationStatusUpdateRequest;

import com.example.jobtracker.entity.ApplicationStatus;
import com.example.jobtracker.entity.ApplicationStatusHistory;
import com.example.jobtracker.entity.JobApplication;

import com.example.jobtracker.exception.ResourceNotFoundException;

import com.example.jobtracker.repository.ApplicationStatusHistoryRepository;
import com.example.jobtracker.repository.JobApplicationRepository;

import com.example.jobtracker.service.ApplicationStatusHistoryService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ApplicationStatusHistoryServiceImpl
        implements ApplicationStatusHistoryService {

    private final JobApplicationRepository jobApplicationRepository;

    private final ApplicationStatusHistoryRepository historyRepository;

    public ApplicationStatusHistoryServiceImpl(
            JobApplicationRepository jobApplicationRepository,
            ApplicationStatusHistoryRepository historyRepository) {

        this.jobApplicationRepository = jobApplicationRepository;
        this.historyRepository = historyRepository;
    }

    @Override
    public ApplicationStatusHistoryResponse updateApplicationStatus(
            Long jobApplicationId,
            ApplicationStatusUpdateRequest request) {

        // 1. Find the job application
        JobApplication jobApplication =
                jobApplicationRepository.findById(jobApplicationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Job application not found with ID: "
                                                + jobApplicationId
                                )
                        );

        // 2. Get the existing status
        ApplicationStatus previousStatus =
                jobApplication.getStatus();

        // 3. Get the requested new status
        ApplicationStatus newStatus = request.getNewStatus();

        // 4. Prevent duplicate status history
        if (previousStatus == newStatus) {
            throw new IllegalArgumentException(
                    "Application already has this status"
            );
        }

        // 5. Update the job application status
        jobApplication.setStatus(newStatus);

        jobApplicationRepository.save(jobApplication);

        // 6. Create status history record
        ApplicationStatusHistory history =
                new ApplicationStatusHistory();

        history.setJobApplication(jobApplication);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(newStatus);
        history.setRemarks(request.getRemarks());

        // 7. Save history
        ApplicationStatusHistory savedHistory =
                historyRepository.save(history);

        // 8. Return response
        return mapToResponse(savedHistory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationStatusHistoryResponse> getStatusHistory(
            Long jobApplicationId) {

        // Check whether job application exists
        if (!jobApplicationRepository.existsById(jobApplicationId)) {
            throw new ResourceNotFoundException(
                    "Job application not found with ID: "
                            + jobApplicationId
            );
        }

        // Fetch history records
        List<ApplicationStatusHistory> historyList =
                historyRepository
                        .findByJobApplication_IdOrderByChangedAtDesc(
                                jobApplicationId
                        );

        // Convert entity to DTO
        return historyList.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Entity to DTO mapping
    private ApplicationStatusHistoryResponse mapToResponse(
            ApplicationStatusHistory history) {

        ApplicationStatusHistoryResponse response =
                new ApplicationStatusHistoryResponse();

        response.setId(history.getId());

        response.setJobApplicationId(
                history.getJobApplication().getId()
        );

        response.setPreviousStatus(history.getPreviousStatus());

        response.setNewStatus(history.getNewStatus());

        response.setChangedAt(history.getChangedAt());

        response.setRemarks(history.getRemarks());

        return response;
    }
}

