package com.ozcansude.springbasics.task.exception;

public class TaskNotFoundException extends RuntimeException {
    private Long id;
    public TaskNotFoundException(Long id){
        this.id = id;
    }
    public TaskNotFoundException(String message) {
        super(message);
    }
}
