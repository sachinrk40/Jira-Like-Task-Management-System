package com.taskmanagement.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskCommentResponse {

    private Long id;

    private Long taskId;

    private Long userId;

    private String userName;

    private String commentText;

    private LocalDateTime createdAt;

}