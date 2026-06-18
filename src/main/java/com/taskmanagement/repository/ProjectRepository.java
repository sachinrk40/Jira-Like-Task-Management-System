package com.taskmanagement.repository;

import com.taskmanagement.entity.Project;
import com.taskmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByCreatedBy(User user);

    List<Project> findByCreatedById(Long userId);

    List<Project> findByNameContainingIgnoreCase(String keyword);

    long countByCreatedById(Long userId);

}