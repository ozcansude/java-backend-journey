package com.ozcansude.springbasics.task.dto;

import com.ozcansude.springbasics.task.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;

public record TaskResponseDTO (
        @NotBlank
        Long id,
        @NotBlank
        String title,
        @NotBlank
        String descriptions,
        @NotBlank
        TaskStatus status){
}
