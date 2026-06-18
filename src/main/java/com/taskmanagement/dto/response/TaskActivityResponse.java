package com.taskmanagement.dto.response;

import com.taskmanagement.enums.ActivityType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskActivityResponse {

    private Long id;

    private Long taskId;

    private ActivityType activityType;

    private String oldValue;

    private String newValue;

    private Long updatedByUserId;

    private String updatedByUserName;

    private LocalDateTime timestamp;

}