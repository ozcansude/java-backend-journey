package com.ozcansude.springbasics.task.dto;

import com.ozcansude.springbasics.task.model.TaskStatus;

public record TaskResponseDTO (
        Long id,
        String title,
        String description,
        TaskStatus status){
}
