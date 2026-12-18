package com.example.jobtracker.service.impl;

import com.example.jobtracker.dto.ReminderRequest;
import com.example.jobtracker.dto.ReminderResponse;
import com.example.jobtracker.entity.JobApplication;
import com.example.jobtracker.entity.Reminder;
import com.example.jobtracker.entity.ReminderStatus;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.repository.ReminderRepository;
import com.example.jobtracker.exception.ResourceNotFoundException;
import com.example.jobtracker.service.ReminderService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository reminderRepository;
    private final JobApplicationRepository jobApplicationRepository;

    public ReminderServiceImpl(
            ReminderRepository reminderRepository,
            JobApplicationRepository jobApplicationRepository
    ) {
        this.reminderRepository = reminderRepository;
        this.jobApplicationRepository = jobApplicationRepository;
    }

    @Override
    public ReminderResponse createReminder(
            Long jobApplicationId,
            ReminderRequest request
    ) {
        JobApplication jobApplication =
                jobApplicationRepository.findById(jobApplicationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Job application not found with id: "
                                                + jobApplicationId
                                )
                        );

        Reminder reminder = new Reminder();

        reminder.setJobApplication(jobApplication);
        applyRequest(reminder, request);

        if (request.getStatus() == null) {
            reminder.setStatus(ReminderStatus.PENDING);
        }

        return mapToResponse(reminderRepository.save(reminder));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReminderResponse> getRemindersByJobApplication(
            Long jobApplicationId
    ) {
        if (!jobApplicationRepository.existsById(jobApplicationId)) {
            throw new ResourceNotFoundException(
                    "Job application not found with id: " + jobApplicationId
            );
        }

        return reminderRepository
                .findByJobApplication_IdOrderByReminderDateTimeAsc(
                        jobApplicationId
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReminderResponse getReminderById(Long reminderId) {
        Reminder reminder = findReminder(reminderId);
        return mapToResponse(reminder);
    }

    @Override
    public ReminderResponse updateReminder(
            Long reminderId,
            ReminderRequest request
    ) {
        Reminder reminder = findReminder(reminderId);

        applyRequest(reminder, request);

        return mapToResponse(reminderRepository.save(reminder));
    }

    @Override
    public void deleteReminder(Long reminderId) {
        Reminder reminder = findReminder(reminderId);
        reminderRepository.delete(reminder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReminderResponse> getUpcomingReminders() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextSevenDays = now.plusDays(7);

        return reminderRepository
                .findByStatusAndReminderDateTimeBetweenOrderByReminderDateTimeAsc(
                        ReminderStatus.PENDING,
                        now,
                        nextSevenDays
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ReminderResponse completeReminder(Long reminderId) {
        Reminder reminder = findReminder(reminderId);

        reminder.setStatus(ReminderStatus.COMPLETED);

        return mapToResponse(reminderRepository.save(reminder));
    }

    private Reminder findReminder(Long reminderId) {
        return reminderRepository.findById(reminderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Reminder not found with id: " + reminderId
                        )
                );
    }

    private void applyRequest(
            Reminder reminder,
            ReminderRequest request
    ) {
        reminder.setTitle(request.getTitle());
        reminder.setDescription(request.getDescription());
        reminder.setReminderDateTime(request.getReminderDateTime());
        reminder.setReminderType(request.getReminderType());

        if (request.getStatus() != null) {
            reminder.setStatus(request.getStatus());
        }
    }

    private ReminderResponse mapToResponse(Reminder reminder) {
        ReminderResponse response = new ReminderResponse();

        response.setId(reminder.getId());
        response.setJobApplicationId(
                reminder.getJobApplication().getId()
        );
        response.setTitle(reminder.getTitle());
        response.setDescription(reminder.getDescription());
        response.setReminderDateTime(reminder.getReminderDateTime());
        response.setReminderType(reminder.getReminderType());
        response.setStatus(reminder.getStatus());
        response.setCreatedAt(reminder.getCreatedAt());
        response.setUpdatedAt(reminder.getUpdatedAt());

        return response;
    }
}

