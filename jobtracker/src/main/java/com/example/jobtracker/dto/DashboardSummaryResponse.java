package com.example.jobtracker.dto;

import java.util.List;

public class DashboardSummaryResponse {

    private long totalApplications;
    private List<ApplicationStatusCountResponse> applicationsByStatus;

    public DashboardSummaryResponse() {
    }

    public DashboardSummaryResponse(
            long totalApplications,
            List<ApplicationStatusCountResponse> applicationsByStatus
    ) {
        this.totalApplications = totalApplications;
        this.applicationsByStatus = applicationsByStatus;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(long totalApplications) {
        this.totalApplications = totalApplications;
    }

    public List<ApplicationStatusCountResponse> getApplicationsByStatus() {
        return applicationsByStatus;
    }

    public void setApplicationsByStatus(
            List<ApplicationStatusCountResponse> applicationsByStatus
    ) {
        this.applicationsByStatus = applicationsByStatus;
    }
}
