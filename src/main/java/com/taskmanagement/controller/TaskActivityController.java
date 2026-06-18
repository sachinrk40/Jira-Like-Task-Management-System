package com.taskmanagement.controller;

import com.taskmanagement.dto.response.ApiResponse;
import com.taskmanagement.dto.response.TaskActivityResponse;
import com.taskmanagement.service.TaskActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/task-activities")
@RequiredArgsConstructor
@Tag(name = "Task Activity Management", description = "APIs for viewing task activity history and audit logs")
public class TaskActivityController {

    private final TaskActivityService taskActivityService;

    @GetMapping("/task/{taskId}")
    @Operation(summary = "Get Task Activity History", description = "Retrieve all activity records for a specific task")
    public ResponseEntity<ApiResponse<List<TaskActivityResponse>>> getTaskActivities(@PathVariable Long taskId) {

        List<TaskActivityResponse> response = taskActivityService.getTaskActivities(taskId);

        return ResponseEntity.ok(ApiResponse.success("Task activities retrieved successfully", response));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get Activities By User", description = "Retrieve all task activities performed by a specific user")
    public ResponseEntity<ApiResponse<List<TaskActivityResponse>>> getActivitiesByUser(@PathVariable Long userId) {

        List<TaskActivityResponse> response = taskActivityService.getActivitiesByUser(userId);

        return ResponseEntity.ok(ApiResponse.success("Activities retrieved successfully", response));
    }

}