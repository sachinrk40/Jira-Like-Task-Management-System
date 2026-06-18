package com.taskmanagement.service.impl;

import com.taskmanagement.dto.response.TaskActivityResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.TaskActivity;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.ActivityType;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.mapper.TaskActivityMapper;
import com.taskmanagement.repository.TaskActivityRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.TaskActivityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskActivityServiceImpl implements TaskActivityService {

    private final TaskActivityRepository taskActivityRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskActivityMapper taskActivityMapper;

    // Create Activity Log
    @Override
    public void createActivity(Task task, ActivityType activityType,
                               String oldValue, String newValue, User updatedBy) {

        log.info("Creating activity for task {} type {}", task.getId(), activityType);

        TaskActivity activity = taskActivityMapper.toEntity(task, activityType,
                                                        oldValue, newValue, updatedBy);

        taskActivityRepository.save(activity);

        log.info("Activity saved successfully for task {}", task.getId());
    }

    // Get Task Activities
    @Override
    public List<TaskActivityResponse> getTaskActivities(Long taskId) {

        log.info("Fetching activity history for task : {}", taskId);

        if (!taskRepository.existsById(taskId)) {
            log.error("Task not found : {}", taskId);

            throw new ResourceNotFoundException("Task not found with id : " + taskId);
        }

        List<TaskActivity> activities = taskActivityRepository.findByTaskIdOrderByTimestampDesc(taskId);
        log.info("Found {} activities for task {}", activities.size(), taskId);

        return activities.stream()
                .map(taskActivityMapper::toResponse)
                .toList();
    }

    // Get Activities By User
    @Override
    public List<TaskActivityResponse> getActivitiesByUser(Long userId) {
        log.info("Fetching activities by user : {}", userId);

        if (!userRepository.existsById(userId)) {
            log.error("User not found : {}", userId);

            throw new ResourceNotFoundException("User not found with id : " + userId);
        }

        List<TaskActivity> activities = taskActivityRepository.findByUpdatedById(userId);
        log.info("Found {} activities by user {}", activities.size(), userId);

        return activities.stream()
                .map(taskActivityMapper::toResponse)
                .toList();
    }

}