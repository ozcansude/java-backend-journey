package com.ozcansude.springbasics.task.dto;


import jakarta.validation.constraints.NotBlank;

public record TaskRequestDTO(@NotBlank(message = "Title cannot be blank")
                              String title,
                             @NotBlank(message = "Description cannot be blank")
                              String description) { }
