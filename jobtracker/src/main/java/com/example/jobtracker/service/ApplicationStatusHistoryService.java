package com.example.jobtracker.service;

import com.example.jobtracker.dto.ApplicationStatusHistoryResponse;
import com.example.jobtracker.dto.ApplicationStatusUpdateRequest;

import java.util.List;

public interface ApplicationStatusHistoryService {

    ApplicationStatusHistoryResponse updateApplicationStatus(
            Long jobApplicationId,
            ApplicationStatusUpdateRequest request
    );

    List<ApplicationStatusHistoryResponse> getStatusHistory(
            Long jobApplicationId
    );
}

