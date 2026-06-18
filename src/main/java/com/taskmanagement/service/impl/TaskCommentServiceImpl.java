package com.taskmanagement.service.impl;

import com.taskmanagement.dto.request.TaskCommentRequest;
import com.taskmanagement.dto.response.TaskCommentResponse;
import com.taskmanagement.entity.Task;
import com.taskmanagement.entity.TaskComment;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.ActivityType;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.mapper.TaskCommentMapper;
import com.taskmanagement.repository.TaskCommentRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.TaskActivityService;
import com.taskmanagement.service.TaskCommentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskCommentServiceImpl implements TaskCommentService {

    private final TaskCommentRepository taskCommentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskCommentMapper taskCommentMapper;
    private final TaskActivityService taskActivityService;

    // Add Comment
    @Override
    public TaskCommentResponse addComment(Long taskId, TaskCommentRequest request) {
        log.info("Adding comment to task : {}", taskId);

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + taskId));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + request.getUserId()));

        TaskComment comment = taskCommentMapper.toEntity(request, task, user);

        TaskComment savedComment = taskCommentRepository.save(comment);

        // Audit Activity
        taskActivityService.createActivity(task, ActivityType.COMMENT_ADDED,
                null, request.getCommentText(), user);

        log.info("Comment added successfully with id : {}", savedComment.getId());
        return taskCommentMapper.toResponse(savedComment);
    }

    // Get Comments By Task
    @Override
    public List<TaskCommentResponse> getCommentsByTask(Long taskId) {

        log.info("Fetching comments for task : {}", taskId);

        if (!taskRepository.existsById(taskId)) {
            throw new ResourceNotFoundException("Task not found with id : " + taskId);
        }

        List<TaskComment> comments = taskCommentRepository.findByTaskId(taskId);

        log.info("Found {} comments for task {}", comments.size(), taskId);

        return comments.stream()
                .map(taskCommentMapper::toResponse)
                .toList();
    }

    // Get Comments By User
    @Override
    public List<TaskCommentResponse> getCommentsByUser(Long userId) {
        log.info("Fetching comments by user : {}", userId);

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id : " + userId);
        }

        List<TaskComment> comments = taskCommentRepository.findByUserId(userId);

        log.info("Found {} comments by user {}", comments.size(), userId);
        return comments.stream()
                .map(taskCommentMapper::toResponse)
                .toList();
    }

    // Delete Comment
    @Override
    public void deleteComment(Long commentId) {
        log.info("Deleting comment : {}", commentId);

        TaskComment comment = taskCommentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found with id : " + commentId));

        taskCommentRepository.delete(comment);

        log.info("Comment deleted successfully : {}", commentId);
    }

}