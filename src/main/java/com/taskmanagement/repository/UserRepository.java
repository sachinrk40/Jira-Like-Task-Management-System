package com.taskmanagement.repository;

import com.taskmanagement.entity.User;
import com.taskmanagement.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    boolean existsByEmailAndIdNot(String email, Long id);

    long countByRole(Role role);

}