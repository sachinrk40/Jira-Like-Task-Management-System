package com.taskmanagement.dto.request;

import com.taskmanagement.enums.TaskPriority;
import com.taskmanagement.enums.TaskStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskFilterRequest {    // Used for filtering and pagination

    private TaskStatus status;

    private TaskPriority priority;

    private Long projectId;

    private Long assignedUserId;

    private String keyword;

}