package com.example.jobtracker.service;

import com.example.jobtracker.dto.InterviewRequest;
import com.example.jobtracker.dto.InterviewResponse;

import java.util.List;

public interface InterviewService {

    InterviewResponse createInterview(
            Long jobApplicationId,
            InterviewRequest request
    );

    List<InterviewResponse> getInterviewsByJobApplication(
            Long jobApplicationId
    );

    InterviewResponse getInterviewById(Long interviewId);

    InterviewResponse updateInterview(
            Long interviewId,
            InterviewRequest request
    );

    void deleteInterview(Long interviewId);
}

