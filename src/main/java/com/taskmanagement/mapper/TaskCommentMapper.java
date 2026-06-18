package com.taskmanagement.mapper;

import com.taskmanagement.dto.request.TaskCommentRequest;
import com.taskmanagement.dto.response.TaskCommentResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.TaskComment;
import com.taskmanagement.entity.User;
import org.springframework.stereotype.Component;

@Component
public class TaskCommentMapper {

    public TaskComment toEntity(TaskCommentRequest request, Task task, User user) {

        TaskComment comment = new TaskComment();
        comment.setTask(task);
        comment.setUser(user);
        comment.setCommentText(request.getCommentText());

        return comment;
    }

    public TaskCommentResponse toResponse(TaskComment comment) {
        if (comment == null) return null;

        return TaskCommentResponse.builder()
                .id(comment.getId())
                .taskId(comment.getTask().getId())
                .userId(comment.getUser().getId())
                .userName(comment.getUser().getName())
                .commentText(comment.getCommentText())
                .createdAt(comment.getCreatedAt())
                .build();
    }

    public void updateEntity(TaskComment comment, TaskCommentRequest request) {

        comment.setCommentText(request.getCommentText());
    }

}