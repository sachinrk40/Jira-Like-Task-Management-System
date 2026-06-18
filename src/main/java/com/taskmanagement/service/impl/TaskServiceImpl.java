package com.taskmanagement.service.impl;

import com.taskmanagement.dto.request.TaskFilterRequest;
import com.taskmanagement.dto.request.TaskRequest;
import com.taskmanagement.dto.request.TaskUpdateRequest;
import com.taskmanagement.dto.response.TaskResponse;
import com.taskmanagement.entity.Project;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.ActivityType;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.mapper.TaskMapper;
import com.taskmanagement.repository.ProjectRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.TaskActivityService;
import com.taskmanagement.service.TaskService;
import com.taskmanagement.specification.TaskSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskMapper taskMapper;
    private final TaskActivityService taskActivityService;

    // Create Task
    @Override
    public TaskResponse createTask(TaskRequest request) {
        log.info("Creating task : {}", request.getTitle());

        User assignedUser = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id : "
                        + request.getAssignedUserId()));

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id : "
                        + request.getProjectId()));

        Task task = taskMapper.toEntity(request, assignedUser, project);

        Task savedTask = taskRepository.save(task);

        // Audit Log
        taskActivityService.createActivity(savedTask, ActivityType.CREATED,
                        null, "Task Created", assignedUser);

        log.info("Task created successfully with id : {}", savedTask.getId());
        return taskMapper.toResponse(savedTask);
    }

    // Get Task By ID
    @Override
    public TaskResponse getTaskById(Long id) {
        log.info("Fetching task : {}", id);

        Task task = taskRepository.findById(id).orElseThrow(() -> {
            log.error("Task not found with id : {}", id);

            return new ResourceNotFoundException("Task not found with id : " + id); });

        return taskMapper.toResponse(task);
    }

    // Get All Tasks
    @Override
    public Page<TaskResponse> getAllTasks(int page, int size, String sortBy, String sortDirection) {
        log.info("Fetching tasks page={}, size={}, sortBy={}, direction={}", page, size, sortBy, sortDirection);

        Sort sort = sortDirection.equalsIgnoreCase("DESC")
                        ? Sort.by(sortBy).descending()
                        : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Task> taskPage = taskRepository.findAll(pageable);

        return taskPage.map(taskMapper::toResponse);
    }

    // Update Task
    @Override
    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {
        log.info("Updating task : {}", id);

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + id));

        String oldStatus = existingTask.getStatus() != null ? existingTask.getStatus().name() : null;

        String oldPriority = existingTask.getPriority() != null ? existingTask.getPriority().name() : null;

        Long oldAssignedUserId = existingTask.getAssignedUser().getId();

        User assignedUser = existingTask.getAssignedUser();

        // Re-assign user if provided
        if (request.getAssignedUserId() != null) {

            assignedUser = userRepository.findById(request.getAssignedUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id : "
                            + request.getAssignedUserId()));
        }

        taskMapper.updateEntity(existingTask, request, assignedUser);

        Task updatedTask = taskRepository.save(existingTask);

        // Status Changed Audit
        if (request.getStatus() != null && !oldStatus.equals(request.getStatus().name())) {

            taskActivityService.createActivity(updatedTask, ActivityType.STATUS_CHANGED,
                                    oldStatus, request.getStatus().name(), assignedUser);
        }

        // Priority Changed Audit
        if (request.getPriority() != null && !oldPriority.equals(request.getPriority().name())) {

            taskActivityService.createActivity(updatedTask, ActivityType.PRIORITY_CHANGED,
                                    oldPriority, request.getPriority().name(), assignedUser);
        }

        // User Reassignment Audit
        if (request.getAssignedUserId() != null && !oldAssignedUserId.equals(request.getAssignedUserId())) {

            taskActivityService.createActivity(updatedTask, ActivityType.ASSIGNED,
                    oldAssignedUserId.toString(), request.getAssignedUserId().toString(), assignedUser);
        }

        // Generic Update Audit
        taskActivityService.createActivity(updatedTask, ActivityType.UPDATED,
                            null, "Task Updated", assignedUser);

        log.info("Task updated successfully : {}", updatedTask.getId());
        return taskMapper.toResponse(updatedTask);
    }

    // Delete Task
    @Override
    public void deleteTask(Long id) {
        log.info("Deleting task : {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + id));

        taskRepository.delete(task);

        log.info("Task deleted successfully : {}", id);
    }

    // Get Tasks By Project ID
    @Override
    public List<TaskResponse> getTasksByProject(Long projectId) {

        log.info("Fetching tasks for project : {}", projectId);

        if (!projectRepository.existsById(projectId)) {
            log.error("Project not found : {}", projectId);

            throw new ResourceNotFoundException("Project not found with id : " + projectId);
        }

        List<Task> tasks = taskRepository.findByProjectId(projectId);
        log.info("Found {} tasks for project {}", tasks.size(), projectId);

        return tasks.stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // Get Tasks By User ID
    @Override
    public List<TaskResponse> getTasksByUser(Long userId) {
        log.info("Fetching tasks assigned to user : {}", userId);

        if (!userRepository.existsById(userId)) {
            log.error("User not found : {}", userId);

            throw new ResourceNotFoundException("User not found with id : " + userId);
        }

        List<Task> tasks = taskRepository.findByAssignedUserId(userId);
        log.info("Found {} tasks assigned to user {}", tasks.size(), userId);

        return tasks.stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // Get Tasks By Status
    @Override
    public List<TaskResponse> getTasksByStatus(TaskStatus status) {
        log.info("Fetching tasks with status : {}", status);

        List<Task> tasks = taskRepository.findByStatus(status);
        log.info("Found {} tasks with status {}", tasks.size(), status);

        return tasks.stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // Get All Overdue Tasks
    @Override
    public List<TaskResponse> getOverdueTasks() {
        log.info("Fetching overdue tasks");

        List<Task> overdueTasks = taskRepository.findByDueDateBefore(LocalDate.now())
                .stream()
                .filter(task -> task.getStatus() != TaskStatus.DONE)
                .toList();

        log.info("Found {} overdue tasks", overdueTasks.size());

        return overdueTasks.stream()
                .map(taskMapper::toResponse)
                .toList();
    }

    // Filter the Tasks
    @Override
    public Page<TaskResponse> filterTasks(TaskFilterRequest filterRequest, int page, int size) {

        log.info("Filtering tasks. Status={}, Priority={}, Project={}, User={}, Keyword={}",
                filterRequest.getStatus(),
                filterRequest.getPriority(),
                filterRequest.getProjectId(),
                filterRequest.getAssignedUserId(),
                filterRequest.getKeyword());

        Specification<Task> specification = Specification.<Task>unrestricted()
                .and(TaskSpecification.hasStatus(filterRequest.getStatus()))
                .and(TaskSpecification.hasPriority(filterRequest.getPriority()))
                .and(TaskSpecification.hasProject(filterRequest.getProjectId()))
                .and(TaskSpecification.hasAssignedUser(filterRequest.getAssignedUserId()))
                .and(TaskSpecification.keywordSearch(filterRequest.getKeyword()));

        Pageable pageable = PageRequest.of(page, size);

        Page<Task> taskPage = taskRepository.findAll(specification, pageable);

        log.info("Filtered task count : {}", taskPage.getTotalElements());
        return taskPage.map(taskMapper::toResponse);
    }

    // Search the Tasks
    @Override
    public Page<TaskResponse> searchTasks(String keyword, int page, int size) {
        log.info("Searching tasks with keyword : {}", keyword);

        Pageable pageable = PageRequest.of(page, size);

        Page<Task> taskPage = taskRepository.searchTasks(keyword, pageable);
        log.info("Found {} matching tasks", taskPage.getTotalElements());

        return taskPage.map(taskMapper::toResponse);
    }

}