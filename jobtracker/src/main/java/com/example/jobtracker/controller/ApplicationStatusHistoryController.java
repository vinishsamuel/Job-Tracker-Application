package com.example.jobtracker.controller;

import com.example.jobtracker.dto.ApplicationStatusHistoryResponse;
import com.example.jobtracker.dto.ApplicationStatusUpdateRequest;

import com.example.jobtracker.service.ApplicationStatusHistoryService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@CrossOrigin("http://localhost:5173")
public class ApplicationStatusHistoryController {

    private final ApplicationStatusHistoryService service;

    public ApplicationStatusHistoryController(
            ApplicationStatusHistoryService service) {
        this.service = service;
    }

    // UPDATE APPLICATION STATUS
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApplicationStatusHistoryResponse>
    updateApplicationStatus(
            @PathVariable Long id,
            @Valid @RequestBody ApplicationStatusUpdateRequest request) {

        ApplicationStatusHistoryResponse response =
                service.updateApplicationStatus(id, request);

        return ResponseEntity.ok(response);
    }

    // GET APPLICATION STATUS HISTORY
    @GetMapping("/{id}/status-history")
    public ResponseEntity<List<ApplicationStatusHistoryResponse>>
    getStatusHistory(@PathVariable Long id) {

        List<ApplicationStatusHistoryResponse> history =
                service.getStatusHistory(id);

        return ResponseEntity.ok(history);
    }
}

