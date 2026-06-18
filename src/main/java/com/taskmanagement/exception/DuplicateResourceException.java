package com.taskmanagement.exception;

// Used when duplicate data exists
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }

}