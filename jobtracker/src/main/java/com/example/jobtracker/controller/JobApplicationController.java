package com.example.jobtracker.controller;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.service.JobApplicationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
@CrossOrigin("http://localhost:5173")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(
            JobApplicationService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<JobApplicationResponse> createJobApplication(
            @Valid @RequestBody JobApplicationRequest request) {

        JobApplicationResponse response =
                service.createJobApplication(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> getJobApplicationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getJobApplicationById(id)
        );
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<JobApplicationResponse>> getAllJobApplications() {

        return ResponseEntity.ok(
                service.getAllJobApplications()
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<JobApplicationResponse> updateJobApplication(
            @PathVariable Long id,
            @Valid @RequestBody JobApplicationRequest request) {

        return ResponseEntity.ok(
                service.updateJobApplication(id, request)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(
            @PathVariable Long id) {

        service.deleteJobApplication(id);

        return ResponseEntity.noContent().build();
    }
}
