package com.example.jobtracker.service;

import com.example.jobtracker.dto.DashboardSummaryResponse;
import com.example.jobtracker.dto.JobTypeCountResponse;
import com.example.jobtracker.dto.InterviewResponse;
import com.example.jobtracker.dto.ReminderResponse;
import com.example.jobtracker.dto.JobApplicationResponse;

import java.util.List;

public interface DashboardService {

    DashboardSummaryResponse getSummary();

    List<JobTypeCountResponse> getApplicationsByType();

    List<InterviewResponse> getUpcomingInterviews();

    List<ReminderResponse> getPendingReminders();

    List<JobApplicationResponse> getRecentApplications();
}
