package com.taskmanagement.exception;

// Useful for project-specific business rules
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

}