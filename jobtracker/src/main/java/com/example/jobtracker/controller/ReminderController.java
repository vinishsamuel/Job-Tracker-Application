package com.example.jobtracker.controller;

import com.example.jobtracker.dto.ReminderRequest;
import com.example.jobtracker.dto.ReminderResponse;
import com.example.jobtracker.service.ReminderService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("http://localhost:5173")
public class ReminderController {

    private final ReminderService reminderService;

    public ReminderController(ReminderService reminderService) {
        this.reminderService = reminderService;
    }

    @PostMapping("/job-applications/{jobApplicationId}/reminders")
    @ResponseStatus(HttpStatus.CREATED)
    public ReminderResponse createReminder(
            @PathVariable Long jobApplicationId,
            @Valid @RequestBody ReminderRequest request
    ) {
        return reminderService.createReminder(
                jobApplicationId,
                request
        );
    }

    @GetMapping("/job-applications/{jobApplicationId}/reminders")
    public List<ReminderResponse> getReminders(
            @PathVariable Long jobApplicationId
    ) {
        return reminderService.getRemindersByJobApplication(
                jobApplicationId
        );
    }

    @GetMapping("/reminders/upcoming")
    public List<ReminderResponse> getUpcomingReminders() {
        return reminderService.getUpcomingReminders();
    }

    @GetMapping("/reminders/{reminderId}")
    public ReminderResponse getReminderById(
            @PathVariable Long reminderId
    ) {
        return reminderService.getReminderById(reminderId);
    }

    @PutMapping("/reminders/{reminderId}")
    public ReminderResponse updateReminder(
            @PathVariable Long reminderId,
            @Valid @RequestBody ReminderRequest request
    ) {
        return reminderService.updateReminder(reminderId, request);
    }

    @PatchMapping("/reminders/{reminderId}/complete")
    public ReminderResponse completeReminder(
            @PathVariable Long reminderId
    ) {
        return reminderService.completeReminder(reminderId);
    }

    @DeleteMapping("/reminders/{reminderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReminder(
            @PathVariable Long reminderId
    ) {
        reminderService.deleteReminder(reminderId);
    }
}

