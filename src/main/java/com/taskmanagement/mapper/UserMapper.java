package com.taskmanagement.mapper;

import com.taskmanagement.dto.request.UserRequest;
import com.taskmanagement.dto.response.UserResponse;
import com.taskmanagement.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequest request) {
        if (request == null) return null;

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setCreatedAt(user.getCreatedAt());

        return user;
    }

    public UserResponse toResponse(User user) {
        if (user == null) return null;

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public void updateEntity(User user, UserRequest request) {

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
    }

}