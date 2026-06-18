package com.taskmanagement.mapper;

import com.taskmanagement.dto.request.TaskRequest;
import com.taskmanagement.dto.request.TaskUpdateRequest;
import com.taskmanagement.dto.response.TaskResponse;
import com.taskmanagement.entity.Project;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequest request, User assignedUser, Project project) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        task.setAssignedUser(assignedUser);
        task.setProject(project);
        task.setDueDate(request.getDueDate());

        return task;
    }

    public TaskResponse toResponse(Task task) {
        if (task == null) return null;

        boolean overdue = task.getDueDate() != null && task.getDueDate().isBefore(LocalDate.now());

        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .assignedUserId(task.getAssignedUser().getId())
                .assignedUserName(task.getAssignedUser().getName())
                .projectId(task.getProject().getId())
                .projectName(task.getProject().getName())
                .dueDate(task.getDueDate())
                .overdue(overdue)
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }

    public void updateEntity(Task task, TaskUpdateRequest request, User assignedUser) {

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }

        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }

        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }

        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }

        if (assignedUser != null) {
            task.setAssignedUser(assignedUser);
        }
    }

}