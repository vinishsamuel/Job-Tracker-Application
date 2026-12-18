package com.example.jobtracker.service;

import com.example.jobtracker.dto.ReminderRequest;
import com.example.jobtracker.dto.ReminderResponse;

import java.util.List;

public interface ReminderService {

    ReminderResponse createReminder(
            Long jobApplicationId,
            ReminderRequest request
    );

    List<ReminderResponse> getRemindersByJobApplication(
            Long jobApplicationId
    );

    ReminderResponse getReminderById(Long reminderId);

    ReminderResponse updateReminder(
            Long reminderId,
            ReminderRequest request
    );

    void deleteReminder(Long reminderId);

    List<ReminderResponse> getUpcomingReminders();

    ReminderResponse completeReminder(Long reminderId);
}

