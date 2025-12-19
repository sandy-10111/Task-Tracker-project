package com.task.TaskApp.domain.dto;

public record ErrorResponse(
        int status,
        String message,
        String details
) {
}
