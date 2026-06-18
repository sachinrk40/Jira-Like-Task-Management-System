package com.taskmanagement.repository;

import com.taskmanagement.entity.TaskActivity;
import com.taskmanagement.enums.ActivityType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskActivityRepository extends JpaRepository<TaskActivity, Long> {

    List<TaskActivity> findByTaskIdOrderByTimestampDesc(Long taskId);

    List<TaskActivity> findByUpdatedById(Long userId);

    List<TaskActivity> findByActivityType(ActivityType activityType);

    long countByTaskId(Long taskId);

}