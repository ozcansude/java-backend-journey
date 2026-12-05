package com.ozcansude.springbasics.task.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequestDTO(@NotBlank(message = "Title cannot be blank")
                              @Size(max = 100, message = "Title is too long.")
                              String title,
                              @Size(max = 500, message = "Description is too long")
                              String description ){ }
