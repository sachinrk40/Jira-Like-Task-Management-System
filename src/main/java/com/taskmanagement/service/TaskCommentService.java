package com.taskmanagement.service;

import com.taskmanagement.dto.request.TaskCommentRequest;
import com.taskmanagement.dto.response.TaskCommentResponse;

import java.util.List;

public interface TaskCommentService {

    TaskCommentResponse addComment(Long taskId, TaskCommentRequest request);

    List<TaskCommentResponse> getCommentsByTask(Long taskId);

    List<TaskCommentResponse> getCommentsByUser(Long userId);

    void deleteComment(Long commentId);

}