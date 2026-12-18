package com.example.jobtracker.controller;

import com.example.jobtracker.dto.*;
import com.example.jobtracker.service.DashboardService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("http://localhost:5173")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary() {
        return dashboardService.getSummary();
    }

    @GetMapping("/applications-by-type")
    public List<JobTypeCountResponse> getApplicationsByType() {
        return dashboardService.getApplicationsByType();
    }

    @GetMapping("/upcoming-interviews")
    public List<InterviewResponse> getUpcomingInterviews() {
        return dashboardService.getUpcomingInterviews();
    }

    @GetMapping("/pending-reminders")
    public List<ReminderResponse> getPendingReminders() {
        return dashboardService.getPendingReminders();
    }

    @GetMapping("/recent-applications")
    public List<JobApplicationResponse> getRecentApplications() {
        return dashboardService.getRecentApplications();
    }
}
