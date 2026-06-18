package com.taskmanagement.dto.response;

import com.taskmanagement.enums.TaskPriority;
import com.taskmanagement.enums.TaskStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {

    private Long id;

    private String title;

    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private Long assignedUserId;

    private String assignedUserName;

    private Long projectId;

    private String projectName;

    private LocalDate dueDate;

    private boolean overdue;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}