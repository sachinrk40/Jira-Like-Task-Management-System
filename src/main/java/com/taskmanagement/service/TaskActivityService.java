package com.taskmanagement.service;

import com.taskmanagement.dto.response.TaskActivityResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.ActivityType;

import java.util.List;

// Audit tracking service
public interface TaskActivityService {

    // It should NOT be exposed as a REST API
    // Exposing it publicly would allow clients to create fake audit records
    void createActivity(Task task, ActivityType activityType, String oldValue, String newValue, User updatedBy);

    List<TaskActivityResponse> getTaskActivities(Long taskId);

    List<TaskActivityResponse> getActivitiesByUser(Long userId);

}