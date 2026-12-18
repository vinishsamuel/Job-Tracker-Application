package com.example.jobtracker.repository;

import com.example.jobtracker.entity.Reminder;
import com.example.jobtracker.entity.ReminderStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReminderRepository
        extends JpaRepository<Reminder, Long> {

    List<Reminder> findByJobApplication_IdOrderByReminderDateTimeAsc(
            Long jobApplicationId
    );

    List<Reminder> findByStatusAndReminderDateTimeBetweenOrderByReminderDateTimeAsc(
            ReminderStatus status,
            LocalDateTime start,
            LocalDateTime end
    );

    List<Reminder> findByStatusOrderByReminderDateTimeAsc(
            ReminderStatus status
    );

    void deleteByJobApplication_Id(Long jobApplicationId);
}

