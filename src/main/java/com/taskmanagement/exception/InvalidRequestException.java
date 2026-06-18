package com.taskmanagement.exception;

// Used for invalid business requests
public class InvalidRequestException extends RuntimeException {

    public InvalidRequestException(String message) {
        super(message);
    }

}