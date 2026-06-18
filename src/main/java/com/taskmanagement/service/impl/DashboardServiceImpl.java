package com.taskmanagement.service.impl;

import com.taskmanagement.dto.response.DashboardResponse;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.repository.ProjectRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Slf4j
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    // Dashboard Metrics
    @Override
    public DashboardResponse getDashboardMetrics() {
        log.info("Fetching dashboard metrics");

        long totalUsers = userRepository.count();
        long totalProjects = projectRepository.count();
        long totalTasks = taskRepository.count();
        long openTasks = taskRepository.countByStatus(TaskStatus.OPEN);
        long inProgressTasks = taskRepository.countByStatus(TaskStatus.IN_PROGRESS);
        long blockedTasks = taskRepository.countByStatus(TaskStatus.BLOCKED);
        long completedTasks = taskRepository.countByStatus(TaskStatus.DONE);
        long overdueTasks = taskRepository.countByDueDateBefore(LocalDate.now());

        double completionPercentage = 0.0;

        if (totalTasks > 0) {
            completionPercentage = ((double) completedTasks / totalTasks) * 100;
        }

        DashboardResponse response = DashboardResponse.builder()
                .totalUsers(totalUsers)
                .totalProjects(totalProjects)
                .totalTasks(totalTasks)
                .openTasks(openTasks)
                .inProgressTasks(inProgressTasks)
                .blockedTasks(blockedTasks)
                .completedTasks(completedTasks)
                .overdueTasks(overdueTasks)
                .completionPercentage(Math.round(completionPercentage * 100.0) / 100.0)
                .build();

        log.info("Dashboard metrics generated successfully");
        return response;
    }

}