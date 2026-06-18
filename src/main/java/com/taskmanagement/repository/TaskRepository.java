package com.taskmanagement.repository;

import com.taskmanagement.entity.Task;
import com.taskmanagement.enums.TaskPriority;
import com.taskmanagement.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

// Extends JpaSpecificationExecutor to support dynamic filtering via TaskSpecification
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    // Project-scoped queries
    List<Task> findByProjectId(Long projectId);

    Page<Task> findByProjectId(Long projectId, Pageable pageable);

    // User-scoped queries
    List<Task> findByAssignedUserId(Long userId);

    Page<Task> findByAssignedUserId(Long userId, Pageable pageable);

    // Status-scoped queries
    List<Task> findByStatus(TaskStatus status);

    Page<Task> findByStatus(TaskStatus status, Pageable pageable);

    // Priority-scoped queries
    List<Task> findByPriority(TaskPriority priority);

    Page<Task> findByPriority(TaskPriority priority, Pageable pageable);

    // OVERDUE TASKS
    List<Task> findByDueDateBefore(LocalDate date);

    Page<Task> findByDueDateBefore(LocalDate date, Pageable pageable);

    // SEARCH TASKS
    @Query("""
            SELECT t
            FROM Task t
            WHERE LOWER(t.title)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(t.description)
            LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Page<Task> searchTasks(@Param("keyword") String keyword, Pageable pageable);

    // DASHBOARD COUNTS
    long countByStatus(TaskStatus status);

    long countByPriority(TaskPriority priority);

    long countByAssignedUserId(Long userId);

    long countByProjectId(Long projectId);

    long countByDueDateBefore(LocalDate date);

    // PROJECT PROGRESS
    long countByProjectIdAndStatus(Long projectId, TaskStatus status);

    // MULTIPLE FILTERS
    Page<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority,
                                       Pageable pageable);

    Page<Task> findByStatusAndProjectId(TaskStatus status, Long projectId,
                                        Pageable pageable);

    Page<Task> findByPriorityAndProjectId(TaskPriority priority, Long projectId,
                                          Pageable pageable);

    Page<Task> findByStatusAndPriorityAndProjectId(TaskStatus status, TaskPriority priority,
                                                   Long projectId, Pageable pageable);

}