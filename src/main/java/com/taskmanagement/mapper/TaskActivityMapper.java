package com.taskmanagement.mapper;

import com.taskmanagement.dto.response.TaskActivityResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.TaskActivity;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.ActivityType;
import org.springframework.stereotype.Component;

@Component
public class TaskActivityMapper {

    public TaskActivity toEntity(Task task, ActivityType activityType, String oldValue, String newValue, User updatedBy) {

        TaskActivity activity = new TaskActivity();
        activity.setTask(task);
        activity.setActivityType(activityType);
        activity.setOldValue(oldValue);
        activity.setNewValue(newValue);
        activity.setUpdatedBy(updatedBy);

        return activity;
    }

    public TaskActivityResponse toResponse(TaskActivity activity) {
        if (activity == null) return null;

        return TaskActivityResponse.builder()
                .id(activity.getId())
                .taskId(activity.getTask().getId())
                .activityType(activity.getActivityType())
                .oldValue(activity.getOldValue())
                .newValue(activity.getNewValue())
                .updatedByUserId(activity.getUpdatedBy().getId())
                .updatedByUserName(activity.getUpdatedBy().getName())
                .timestamp(activity.getTimestamp())
                .build();
    }

}