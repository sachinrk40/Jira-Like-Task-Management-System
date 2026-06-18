package com.taskmanagement.service.impl;

import com.taskmanagement.dto.request.UserRequest;
import com.taskmanagement.dto.response.UserResponse;
import com.taskmanagement.entity.User;
import com.taskmanagement.enums.Role;
import com.taskmanagement.exception.DuplicateResourceException;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.mapper.UserMapper;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Create User
    @Override
    public UserResponse createUser(UserRequest request) {
        log.info("Creating user with email : {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            log.error("Email already exists : {}", request.getEmail());

            throw new DuplicateResourceException("Email already exists : " + request.getEmail());
        }

        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);

        log.info("User created successfully with id : {}", savedUser.getId());
        return userMapper.toResponse(savedUser);
    }

    // Get User By ID
    @Override
    public UserResponse getUserById(Long id) {
        log.info("Fetching user with id : {}", id);

        User user = userRepository.findById(id).orElseThrow(() -> {
            log.error("User not found with id : {}", id);

            return new ResourceNotFoundException("User not found with id : " + id); });

        return userMapper.toResponse(user);
    }

    // Get All Users
    @Override
    public List<UserResponse> getAllUsers() {
        log.info("Fetching all users");

        List<User> users = userRepository.findAll();
        log.info("Total users found : {}", users.size());

        return users.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // Get Users By Role
    @Override
    public List<UserResponse> getUsersByRole(Role role) {
        log.info("Fetching users by role : {}", role);

        List<User> users = userRepository.findByRole(role);
        log.info("Total users found for role {} : {}", role, users.size());

        return users.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    // Update User
    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        log.info("Updating user with id : {}", id);

        User existingUser = userRepository.findById(id).orElseThrow(() -> {
            log.error("User not found with id : {}", id);

            return new ResourceNotFoundException("User not found with id : " + id); });

        boolean emailExists = userRepository.existsByEmailAndIdNot(request.getEmail(), id);

        if (emailExists) {
            log.error("Email already in use : {}", request.getEmail());

            throw new DuplicateResourceException("Email already exists : " + request.getEmail());
        }

        userMapper.updateEntity(existingUser, request);

        User updatedUser = userRepository.save(existingUser);

        log.info("User updated successfully : {}", updatedUser.getId());
        return userMapper.toResponse(updatedUser);
    }

    // Delete User
    @Override
    public void deleteUser(Long id) {
        log.info("Deleting user with id : {}", id);

        User user = userRepository.findById(id).orElseThrow(() -> {
            log.error("User not found with id : {}", id);

            return new ResourceNotFoundException("User not found with id : " + id); });

        userRepository.delete(user);

        log.info("User deleted successfully with id : {}", id);
    }

}