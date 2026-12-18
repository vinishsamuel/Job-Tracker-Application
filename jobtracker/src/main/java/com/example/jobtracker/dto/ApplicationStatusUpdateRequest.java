package com.example.jobtracker.dto;

import com.example.jobtracker.entity.ApplicationStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ApplicationStatusUpdateRequest {

    @NotNull(message = "New status is required")
    private ApplicationStatus newStatus;

    @Size(max = 2000, message = "Remarks cannot exceed 2000 characters")
    private String remarks;

    // Getters and Setters

    public ApplicationStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(ApplicationStatus newStatus) {
        this.newStatus = newStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}

