package com.taskmanagement.controller;

import com.taskmanagement.dto.request.ProjectRequest;
import com.taskmanagement.dto.response.ApiResponse;
import com.taskmanagement.dto.response.ProjectProgressResponse;
import com.taskmanagement.dto.response.ProjectResponse;
import com.taskmanagement.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@Tag(name = "Project Management", description = "APIs for managing projects")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    @Operation(summary = "Create Project", description = "Create a new project")
    public ResponseEntity<ApiResponse<ProjectResponse>> createProject(@Valid @RequestBody ProjectRequest request) {

        ProjectResponse response = projectService.createProject(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Project created successfully", response));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Project By Id", description = "Retrieve project details by ID")
    public ResponseEntity<ApiResponse<ProjectResponse>> getProjectById(@PathVariable Long id) {

        ProjectResponse response = projectService.getProjectById(id);

        return ResponseEntity.ok(ApiResponse.success("Project retrieved successfully", response));
    }

    @GetMapping
    @Operation(summary = "Get All Projects", description = "Retrieve all projects")
    public ResponseEntity<ApiResponse<List<ProjectResponse>>> getAllProjects() {

        List<ProjectResponse> response = projectService.getAllProjects();

        return ResponseEntity.ok(ApiResponse.success("Projects retrieved successfully", response));
    }

    @GetMapping("/creator/{userId}")
    @Operation(summary = "Get Projects By Creator", description = "Retrieve all projects created by a specific user")
    public ResponseEntity<ApiResponse<List<ProjectResponse>>> getProjectsByCreator(@PathVariable Long userId) {

        List<ProjectResponse> response = projectService.getProjectsByCreator(userId);

        return ResponseEntity.ok(ApiResponse.success("Projects retrieved successfully", response));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Project", description = "Update project details")
    public ResponseEntity<ApiResponse<ProjectResponse>> updateProject(@PathVariable Long id,
                                                                      @Valid @RequestBody ProjectRequest request) {

        ProjectResponse response = projectService.updateProject(id, request);

        return ResponseEntity.ok(ApiResponse.success("Project updated successfully", response));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Project", description = "Delete a project by ID")
    public ResponseEntity<ApiResponse<Void>> deleteProject(@PathVariable Long id) {

        projectService.deleteProject(id);

        return ResponseEntity.ok(ApiResponse.success("Project deleted successfully"));
    }

    @GetMapping("/{id}/progress")
    @Operation(summary = "Get Project Progress", description = "Calculate project completion percentage based on completed tasks")
    public ResponseEntity<ApiResponse<ProjectProgressResponse>> getProgress(@PathVariable Long id) {

        ProjectProgressResponse response = projectService.getProjectProgress(id);

        return ResponseEntity.ok(ApiResponse.success("Project progress retrieved successfully", response));
    }

}