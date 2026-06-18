package com.taskmanagement.service;

import com.taskmanagement.dto.request.TaskFilterRequest;
import com.taskmanagement.dto.request.TaskRequest;
import com.taskmanagement.dto.request.TaskUpdateRequest;
import com.taskmanagement.dto.response.TaskResponse;
import com.taskmanagement.enums.TaskStatus;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    TaskResponse getTaskById(Long id);

    Page<TaskResponse> getAllTasks(int page, int size, String sortBy, String direction);

    TaskResponse updateTask(Long id, TaskUpdateRequest request);

    void deleteTask(Long id);

    List<TaskResponse> getTasksByProject(Long projectId);

    List<TaskResponse> getTasksByUser(Long userId);

    List<TaskResponse> getTasksByStatus(TaskStatus status);

    List<TaskResponse> getOverdueTasks();

    Page<TaskResponse> filterTasks(TaskFilterRequest filter, int page, int size);

    Page<TaskResponse> searchTasks(String keyword, int page, int size);

}