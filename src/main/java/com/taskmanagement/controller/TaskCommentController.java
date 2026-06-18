package com.taskmanagement.controller;

import com.taskmanagement.dto.request.TaskCommentRequest;
import com.taskmanagement.dto.response.ApiResponse;
import com.taskmanagement.dto.response.TaskCommentResponse;
import com.taskmanagement.service.TaskCommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Task Comments", description = "APIs for managing task comments")
public class TaskCommentController {

    private final TaskCommentService taskCommentService;

    @PostMapping("/{taskId}/comments")
    @Operation(summary = "Add Comment", description = "Add a comment to a specific task")
    public ResponseEntity<ApiResponse<TaskCommentResponse>> addComment(
                                                        @PathVariable Long taskId,
                                                        @Valid @RequestBody TaskCommentRequest request) {

        TaskCommentResponse response = taskCommentService.addComment(taskId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Comment added successfully", response));
    }

    @GetMapping("/{taskId}/comments")
    @Operation(summary = "Get Comments By Task", description = "Retrieve all comments for a specific task")
    public ResponseEntity<ApiResponse<List<TaskCommentResponse>>> getComments(@PathVariable Long taskId) {

        List<TaskCommentResponse> response = taskCommentService.getCommentsByTask(taskId);

        return ResponseEntity.ok(ApiResponse.success("Comments retrieved successfully", response));
    }

    @GetMapping("/comments/user/{userId}")
    @Operation(summary = "Get Comments By User", description = "Retrieve all comments created by a specific user")
    public ResponseEntity<ApiResponse<List<TaskCommentResponse>>> getCommentsByUser(@PathVariable Long userId) {

        List<TaskCommentResponse> response = taskCommentService.getCommentsByUser(userId);

        return ResponseEntity.ok(ApiResponse.success("Comments retrieved successfully", response));
    }

    @DeleteMapping("/comments/{commentId}")
    @Operation(summary = "Delete Comment", description = "Delete a comment by ID")
    public ResponseEntity<ApiResponse<Void>> deleteComment(@PathVariable Long commentId) {

        taskCommentService.deleteComment(commentId);

        return ResponseEntity.ok(ApiResponse.success("Comment deleted successfully"));
    }

}