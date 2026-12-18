package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.entity.ApplicationStatus;
import com.example.jobtracker.entity.ApplicationStatusHistory;
import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.exception.ResourceNotFoundException;
import com.example.jobtracker.repository.ApplicationStatusHistoryRepository;
import com.example.jobtracker.repository.InterviewRepository;
import com.example.jobtracker.repository.JobApplicationRepository;


import com.example.jobtracker.repository.ReminderRepository;
import com.example.jobtracker.service.JobApplicationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class JobApplicationServiceImpl
        implements JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final ApplicationStatusHistoryRepository applicationStatusHistoryRepository;
    private final InterviewRepository interviewRepository;
    private final ReminderRepository reminderRepository;

    public JobApplicationServiceImpl(
            JobApplicationRepository jobApplicationRepository, ApplicationStatusHistoryRepository applicationStatusHistoryRepository, InterviewRepository interviewRepository, ReminderRepository reminderRepository) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.applicationStatusHistoryRepository = applicationStatusHistoryRepository;
        this.interviewRepository = interviewRepository;
        this.reminderRepository = reminderRepository;
    }

    @Override
    public JobApplicationResponse createJobApplication(
            JobApplicationRequest request) {

        JobApplication entity = new JobApplication();

        mapRequestToEntity(request, entity);

        if (entity.getStatus() == null) {
            entity.setStatus(ApplicationStatus.APPLIED);
        }

        JobApplication savedEntity = jobApplicationRepository.save(entity);

        ApplicationStatusHistory history =
                new ApplicationStatusHistory();

        history.setJobApplication(savedEntity);
        history.setPreviousStatus(null);
        history.setNewStatus(savedEntity.getStatus());
        history.setRemarks("Initial application status");

        applicationStatusHistoryRepository.save(history);

        return mapToResponse(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public JobApplicationResponse getJobApplicationById(Long id) {

        JobApplication entity = getEntityById(id);

        return mapToResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getAllJobApplications() {

        return jobApplicationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public JobApplicationResponse updateJobApplication(
            Long id, JobApplicationRequest request) {

        JobApplication entity = getEntityById(id);

        mapRequestToEntity(request, entity);

        JobApplication updatedEntity = jobApplicationRepository.save(entity);

        return mapToResponse(updatedEntity);
    }

    @Override
    public void deleteJobApplication(Long id) {

        JobApplication entity = getEntityById(id);

        interviewRepository.deleteByJobApplication_Id(id);

        reminderRepository.deleteByJobApplication_Id(id);

        applicationStatusHistoryRepository.deleteByJobApplication_Id(id);

        jobApplicationRepository.delete(entity);
    }

    private JobApplication getEntityById(Long id) {

        return jobApplicationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job application not found with ID: " + id
                        )
                );
    }

    private void mapRequestToEntity(
            JobApplicationRequest request,
            JobApplication entity) {

        entity.setCompanyName(request.getCompanyName());
        entity.setJobTitle(request.getJobTitle());
        entity.setJobDescription(request.getJobDescription());
        entity.setJobLocation(request.getJobLocation());
        entity.setJobType(request.getJobType());
        entity.setSalary(request.getSalary());
        entity.setApplicationDate(request.getApplicationDate());
        entity.setStatus(request.getStatus());
        entity.setJobPostingUrl(request.getJobPostingUrl());
        entity.setNotes(request.getNotes());
    }

    private JobApplicationResponse mapToResponse(
            JobApplication entity) {

        JobApplicationResponse response =
                new JobApplicationResponse();

        response.setId(entity.getId());
        response.setCompanyName(entity.getCompanyName());
        response.setJobTitle(entity.getJobTitle());
        response.setJobDescription(entity.getJobDescription());
        response.setJobLocation(entity.getJobLocation());
        response.setJobType(entity.getJobType());
        response.setSalary(entity.getSalary());
        response.setApplicationDate(entity.getApplicationDate());
        response.setStatus(entity.getStatus());
        response.setJobPostingUrl(entity.getJobPostingUrl());
        response.setNotes(entity.getNotes());
        response.setCreatedAt(entity.getCreatedAt());
        response.setUpdatedAt(entity.getUpdatedAt());

        return response;
    }
}
