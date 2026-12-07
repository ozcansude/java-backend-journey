package com.ozcansude.springbasics.task.exception;

public class TaskNotFoundException extends RuntimeException {
    private Long id;
    public TaskNotFoundException(Long id) {
        super("Task not found with ID: " + id);
    }
    public TaskNotFoundException(String message) {
        super(message);
    }
}
