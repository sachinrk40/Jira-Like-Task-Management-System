package com.taskmanagement.specification;

import com.taskmanagement.entity.Task;
import com.taskmanagement.enums.TaskPriority;
import com.taskmanagement.enums.TaskStatus;
import org.springframework.data.jpa.domain.Specification;

// Provides composable JPA Specification predicates for dynamic task filtering.
// Intended to be used with TaskRepository which extends JpaSpecificationExecutor
public class TaskSpecification {

    private TaskSpecification() {   // Utility class – no instantiation
    }

    public static Specification<Task> hasStatus(TaskStatus status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Task> hasPriority(TaskPriority priority) {
        return (root, query, cb) ->
                priority == null ? null : cb.equal(root.get("priority"), priority);
    }

    public static Specification<Task> hasProject(Long projectId) {
        return (root, query, cb) ->
                projectId == null ? null : cb.equal(root.get("project").get("id"), projectId);
    }

    public static Specification<Task> hasAssignedUser(Long userId) {
        return (root, query, cb) ->
                userId == null ? null : cb.equal(root.get("assignedUser").get("id"), userId);
    }

    public static Specification<Task> keywordSearch(String keyword) {
        return (root, query, cb) -> {

            if (keyword == null || keyword.isBlank()) {
                return null;
            }

            String pattern = "%" + keyword.toLowerCase() + "%";

            return cb.or(cb.like(cb.lower(root.get("title")), pattern),
                         cb.like(cb.lower(root.get("description")), pattern));
        };
    }

}