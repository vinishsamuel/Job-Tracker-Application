package com.example.jobtracker.controller;

import com.example.jobtracker.dto.InterviewRequest;
import com.example.jobtracker.dto.InterviewResponse;
import com.example.jobtracker.service.InterviewService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:5173")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    // Create interview for a job application
    @PostMapping("/job-applications/{jobApplicationId}/interviews")
    @ResponseStatus(HttpStatus.CREATED)
    public InterviewResponse createInterview(
            @PathVariable Long jobApplicationId,
            @Valid @RequestBody InterviewRequest request
    ) {
        return interviewService.createInterview(
                jobApplicationId,
                request
        );
    }

    // Get all interviews for a job application
    @GetMapping("/job-applications/{jobApplicationId}/interviews")
    public List<InterviewResponse> getInterviews(
            @PathVariable Long jobApplicationId
    ) {
        return interviewService.getInterviewsByJobApplication(
                jobApplicationId
        );
    }

    // Get one interview
    @GetMapping("/interviews/{interviewId}")
    public InterviewResponse getInterviewById(
            @PathVariable Long interviewId
    ) {
        return interviewService.getInterviewById(interviewId);
    }

    // Update interview
    @PutMapping("/interviews/{interviewId}")
    public InterviewResponse updateInterview(
            @PathVariable Long interviewId,
            @Valid @RequestBody InterviewRequest request
    ) {
        return interviewService.updateInterview(interviewId, request);
    }

    // Delete interview
    @DeleteMapping("/interviews/{interviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteInterview(
            @PathVariable Long interviewId
    ) {
        interviewService.deleteInterview(interviewId);
    }
}

