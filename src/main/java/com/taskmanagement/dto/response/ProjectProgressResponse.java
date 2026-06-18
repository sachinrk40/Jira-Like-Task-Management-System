package com.taskmanagement.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectProgressResponse {

    private Long projectId;

    private String projectName;

    private long totalTasks;

    private long completedTasks;

    private double progressPercentage;

}