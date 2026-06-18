package com.taskmanagement.service.impl;

import com.taskmanagement.dto.request.ProjectRequest;
import com.taskmanagement.dto.response.ProjectProgressResponse;
import com.taskmanagement.dto.response.ProjectResponse;
import com.taskmanagement.entity.Project;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.mapper.ProjectMapper;
import com.taskmanagement.repository.ProjectRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.ProjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final ProjectMapper projectMapper;

    // Create Project
    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        log.info("Creating project : {}", request.getName());

        User createdBy = userRepository.findById(request.getCreatedByUserId()).orElseThrow(() -> {
            log.error("Creator user not found : {}", request.getCreatedByUserId());

            return new ResourceNotFoundException("User not found with id : " + request.getCreatedByUserId()); });

        Project project = projectMapper.toEntity(request, createdBy);

        Project savedProject = projectRepository.save(project);

        log.info("Project created successfully : {}", savedProject.getId());
        return projectMapper.toResponse(savedProject);
    }

    // Get Project By ID
    @Override
    public ProjectResponse getProjectById(Long id) {
        log.info("Fetching project : {}", id);

        Project project = projectRepository.findById(id).orElseThrow(() -> {
            log.error("Project not found : {}", id);

            return new ResourceNotFoundException("Project not found with id : " + id); });

        return projectMapper.toResponse(project);
    }

    // Get All Projects
    @Override
    public List<ProjectResponse> getAllProjects() {
        log.info("Fetching all projects");

        List<Project> projects = projectRepository.findAll();
        log.info("Total projects found : {}", projects.size());

        return projects.stream()
                .map(projectMapper::toResponse)
                .toList();
    }

    // Get Projects By Creator
    @Override
    public List<ProjectResponse> getProjectsByCreator(Long userId) {
        log.info("Fetching projects created by user : {}", userId);

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id : " + userId);
        }

        List<Project> projects = projectRepository.findByCreatedById(userId);

        return projects.stream()
                .map(projectMapper::toResponse)
                .toList();
    }

    // Update Project
    @Override
    public ProjectResponse updateProject(Long id, ProjectRequest request) {
        log.info("Updating project with id : {}", id);

        Project existingProject = projectRepository.findById(id).orElseThrow(() -> {
            log.error("Project not found : {}", id);

            return new ResourceNotFoundException("Project not found with id : " + id); });

        User creator = userRepository.findById(request.getCreatedByUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id : "
                        + request.getCreatedByUserId()));

        projectMapper.updateEntity(existingProject, request, creator);

        Project updatedProject = projectRepository.save(existingProject);

        log.info("Project updated successfully : {}", updatedProject.getId());
        return projectMapper.toResponse(updatedProject);
    }

    // Delete Project
    @Override
    public void deleteProject(Long id) {
        log.info("Deleting project : {}", id);

        Project project = projectRepository.findById(id).orElseThrow(() -> {
            log.error("Project not found : {}", id);

            return new ResourceNotFoundException("Project not found with id : " + id); });

        projectRepository.delete(project);

        log.info("Project deleted successfully : {}", id);
    }

    // Project Progress
    @Override
    public ProjectProgressResponse getProjectProgress(Long projectId) {
        log.info("Calculating progress for project : {}", projectId);

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id : " + projectId));

        long totalTasks = taskRepository.countByProjectId(projectId);

        long completedTasks = taskRepository.countByProjectIdAndStatus(projectId, TaskStatus.DONE);

        double progress = 0.0;

        if (totalTasks > 0) {
            progress = ((double) completedTasks / totalTasks) * 100;
        }

        log.info("Project progress calculated. Total={}, Completed={}, Progress={}%",
                                             totalTasks, completedTasks, progress);

        return ProjectProgressResponse.builder()
                .projectId(projectId)
                .projectName(project.getName())
                .totalTasks(totalTasks)
                .completedTasks(completedTasks)
                .progressPercentage(Math.round(progress * 100.0) / 100.0)
                .build();
    }

}