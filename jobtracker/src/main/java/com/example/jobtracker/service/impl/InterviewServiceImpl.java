package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.InterviewRequest;
import com.example.jobtracker.dto.InterviewResponse;
import com.example.jobtracker.entity.Interview;
import com.example.jobtracker.entity.InterviewStatus;
import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.exception.ResourceNotFoundException;
import com.example.jobtracker.repository.InterviewRepository;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.service.InterviewService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;
    private final JobApplicationRepository jobApplicationRepository;

    public InterviewServiceImpl(
            InterviewRepository interviewRepository,
            JobApplicationRepository jobApplicationRepository
    ) {
        this.interviewRepository = interviewRepository;
        this.jobApplicationRepository = jobApplicationRepository;
    }

    @Override
    public InterviewResponse createInterview(
            Long jobApplicationId,
            InterviewRequest request
    ) {
        JobApplication jobApplication =
                jobApplicationRepository.findById(jobApplicationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Job application not found with id: "
                                                + jobApplicationId
                                )
                        );

        Interview interview = new Interview();

        interview.setJobApplication(jobApplication);
        applyRequest(interview, request);

        if (request.getStatus() == null) {
            interview.setStatus(InterviewStatus.SCHEDULED);
        }

        Interview savedInterview = interviewRepository.save(interview);

        return mapToResponse(savedInterview);
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewResponse> getInterviewsByJobApplication(
            Long jobApplicationId
    ) {
        if (!jobApplicationRepository.existsById(jobApplicationId)) {
            throw new ResourceNotFoundException(
                    "Job application not found with id: " + jobApplicationId
            );
        }

        return interviewRepository
                .findByJobApplication_IdOrderByInterviewDateTimeAsc(
                        jobApplicationId
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewResponse getInterviewById(Long interviewId) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Interview not found with id: " + interviewId
                        )
                );

        return mapToResponse(interview);
    }

    @Override
    public InterviewResponse updateInterview(
            Long interviewId,
            InterviewRequest request
    ) {
        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Interview not found with id: " + interviewId
                        )
                );

        applyRequest(interview, request);

        return mapToResponse(interviewRepository.save(interview));
    }

    @Override
    public void deleteInterview(Long interviewId) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Interview not found with id: " + interviewId
                        )
                );

        interviewRepository.delete(interview);
    }

    private void applyRequest(
            Interview interview,
            InterviewRequest request
    ) {
        interview.setInterviewDateTime(request.getInterviewDateTime());
        interview.setInterviewRound(request.getInterviewRound());
        interview.setInterviewMode(request.getInterviewMode());
        interview.setLocation(request.getLocation());
        interview.setMeetingLink(request.getMeetingLink());
        interview.setInterviewerName(request.getInterviewerName());
        interview.setFeedback(request.getFeedback());

        if (request.getStatus() != null) {
            interview.setStatus(request.getStatus());
        }
    }

    private InterviewResponse mapToResponse(Interview interview) {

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
        response.setCreatedAt(interview.getCreatedAt());
        response.setUpdatedAt(interview.getUpdatedAt());

        return response;
    }
}

