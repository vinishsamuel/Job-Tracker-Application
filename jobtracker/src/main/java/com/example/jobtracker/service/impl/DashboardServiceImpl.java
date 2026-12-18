package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.*;
import com.example.jobtracker.entity.*;
import com.example.jobtracker.repository.*;
import com.example.jobtracker.service.DashboardService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final JobApplicationRepository jobApplicationRepository;
    private final InterviewRepository interviewRepository;
    private final ReminderRepository reminderRepository;

    public DashboardServiceImpl(
            JobApplicationRepository jobApplicationRepository,
            InterviewRepository interviewRepository,
            ReminderRepository reminderRepository
    ) {
        this.jobApplicationRepository = jobApplicationRepository;
        this.interviewRepository = interviewRepository;
        this.reminderRepository = reminderRepository;
    }

    @Override
    public DashboardSummaryResponse getSummary() {

        long totalApplications = jobApplicationRepository.count();

        List<ApplicationStatusCountResponse> statusCounts =
                Arrays.stream(ApplicationStatus.values())
                        .map(status -> new ApplicationStatusCountResponse(
                                status,
                                jobApplicationRepository.countByStatus(status)
                        ))
                        .collect(Collectors.toList());

        return new DashboardSummaryResponse(totalApplications, statusCounts);
    }

    @Override
    public List<JobTypeCountResponse> getApplicationsByType() {

        return Arrays.stream(JobType.values())
                .map(jobType -> new JobTypeCountResponse(
                        jobType,
                        jobApplicationRepository.countByJobType(jobType)
                ))
                .collect(Collectors.toList());
    }

    @Override
    public List<InterviewResponse> getUpcomingInterviews() {

        return interviewRepository
                .findByStatusAndInterviewDateTimeAfterOrderByInterviewDateTimeAsc(
                        InterviewStatus.SCHEDULED,
                        LocalDateTime.now()
                )
                .stream()
                .map(interview -> {

                    InterviewResponse response = new InterviewResponse();

                    response.setId(interview.getId());
                    response.setJobApplicationId(
                            interview.getJobApplication().getId()
                    );
                    response.setInterviewDateTime(
                            interview.getInterviewDateTime()
                    );
                    response.setInterviewRound(interview.getInterviewRound());
                    response.setInterviewMode(interview.getInterviewMode());
                    response.setLocation(interview.getLocation());
                    response.setMeetingLink(interview.getMeetingLink());
                    response.setInterviewerName(interview.getInterviewerName());
                    response.setStatus(interview.getStatus());
                    response.setFeedback(interview.getFeedback());

                    return response;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ReminderResponse> getPendingReminders() {

        return reminderRepository
                .findByStatusOrderByReminderDateTimeAsc(ReminderStatus.PENDING)
                .stream()
                .map(reminder -> {

                    ReminderResponse response = new ReminderResponse();

                    response.setId(reminder.getId());
                    response.setJobApplicationId(
                            reminder.getJobApplication().getId()
                    );
                    response.setTitle(reminder.getTitle());
                    response.setDescription(reminder.getDescription());
                    response.setReminderDateTime(
                            reminder.getReminderDateTime()
                    );
                    response.setReminderType(reminder.getReminderType());
                    response.setStatus(reminder.getStatus());

                    return response;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<JobApplicationResponse> getRecentApplications() {

        return jobApplicationRepository
                .findTop5ByOrderByCreatedAtDesc()
                .stream()
                .map(application -> {

                    JobApplicationResponse response =
                            new JobApplicationResponse();

                    response.setId(application.getId());
                    response.setCompanyName(application.getCompanyName());
                    response.setJobTitle(application.getJobTitle());
                    response.setJobDescription(application.getJobDescription());
                    response.setJobLocation(application.getJobLocation());
                    response.setJobType(application.getJobType());
                    response.setSalary(application.getSalary());
                    response.setApplicationDate(application.getApplicationDate());
                    response.setStatus(application.getStatus());
                    response.setJobPostingUrl(application.getJobPostingUrl());
                    response.setNotes(application.getNotes());
                    response.setCreatedAt(application.getCreatedAt());
                    response.setUpdatedAt(application.getUpdatedAt());

                    return response;
                })
                .collect(Collectors.toList());
    }
}
