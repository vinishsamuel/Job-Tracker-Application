package com.example.jobtracker.dto;

import com.example.jobtracker.entity.ApplicationStatus;

public class ApplicationStatusCountResponse {

    private ApplicationStatus status;
    private long count;

    public ApplicationStatusCountResponse() {
    }

    public ApplicationStatusCountResponse(ApplicationStatus status, long count) {
        this.status = status;
        this.count = count;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
