package com.taskmanagement.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private long totalUsers;

    private long totalProjects;

    private long totalTasks;

    private long openTasks;

    private long inProgressTasks;

    private long blockedTasks;

    private long completedTasks;

    private long overdueTasks;

    private double completionPercentage;

}