package com.taskmanagement.controller;

import com.taskmanagement.dto.request.TaskFilterRequest;
import com.taskmanagement.dto.request.TaskRequest;
import com.taskmanagement.dto.request.TaskUpdateRequest;
import com.taskmanagement.dto.response.ApiResponse;
import com.taskmanagement.dto.response.TaskResponse;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Task Management", description = "APIs for managing tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Create Task", description = "Create a new task inside a project")
    public ResponseEntity<ApiResponse<TaskResponse>> createTask(@Valid @RequestBody TaskRequest request) {

        TaskResponse response = taskService.createTask(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Task created successfully", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Task By Id", description = "Retrieve task details by ID")
    public ResponseEntity<ApiResponse<TaskResponse>> getTaskById(@PathVariable Long id) {

        TaskResponse response = taskService.getTaskById(id);

        return ResponseEntity.ok(ApiResponse.success("Task retrieved successfully", response));
    }

    @GetMapping
    @Operation(summary = "Get All Tasks", description = "Retrieve all tasks with pagination and sorting")
    public ResponseEntity<ApiResponse<Page<TaskResponse>>> getAllTasks(
                                                      @RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "10") int size,
                                                      @RequestParam(defaultValue = "id") String sortBy,
                                                      @RequestParam(defaultValue = "asc") String sortDirection) {

        Page<TaskResponse> response = taskService.getAllTasks(page, size, sortBy, sortDirection);

        return ResponseEntity.ok(ApiResponse.success("Tasks retrieved successfully", response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Task", description = "Update task details")
    public ResponseEntity<ApiResponse<TaskResponse>> updateTask(@PathVariable Long id,
                                                                @Valid @RequestBody TaskUpdateRequest request) {

        TaskResponse response = taskService.updateTask(id, request);

        return ResponseEntity.ok(ApiResponse.success("Task updated successfully", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Task", description = "Delete task by ID")
    public ResponseEntity<ApiResponse<Void>> deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);

        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully"));
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get Tasks By Project", description = "Retrieve all tasks belonging to a project")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTasksByProject(@PathVariable Long projectId) {

        List<TaskResponse> response = taskService.getTasksByProject(projectId);

        return ResponseEntity.ok(ApiResponse.success("Tasks retrieved successfully", response));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get Tasks By User", description = "Retrieve all tasks assigned to a user")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTasksByUser(@PathVariable Long userId) {

        List<TaskResponse> response = taskService.getTasksByUser(userId);

        return ResponseEntity.ok(ApiResponse.success("Tasks retrieved successfully", response));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get Tasks By Status", description = "Retrieve tasks by status")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTasksByStatus(@PathVariable TaskStatus status) {

        List<TaskResponse> response = taskService.getTasksByStatus(status);

        return ResponseEntity.ok(ApiResponse.success("Tasks retrieved successfully", response));
    }

    @GetMapping("/search")
    @Operation(summary = "Search Tasks", description = "Search tasks by title or description keyword")
    public ResponseEntity<ApiResponse<Page<TaskResponse>>> searchTasks(
                                                            @RequestParam String keyword,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {

        Page<TaskResponse> response = taskService.searchTasks(keyword, page, size);

        return ResponseEntity.ok(ApiResponse.success("Tasks retrieved successfully", response));
    }

    @PostMapping("/filter")
    @Operation(summary = "Filter Tasks", description = "Filter tasks using status, priority, project, assigned user and keyword")
    public ResponseEntity<ApiResponse<Page<TaskResponse>>> filterTasks(
                                                            @RequestBody TaskFilterRequest request,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {

        Page<TaskResponse> response = taskService.filterTasks(request, page, size);

        return ResponseEntity.ok(ApiResponse.success("Tasks filtered successfully", response));
    }

    @GetMapping("/overdue")
    @Operation(summary = "Get Overdue Tasks", description = "Retrieve all overdue tasks")
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getOverdueTasks() {

        return ResponseEntity
                .ok(ApiResponse.success("Overdue tasks retrieved successfully",
                        taskService.getOverdueTasks()));
    }

}