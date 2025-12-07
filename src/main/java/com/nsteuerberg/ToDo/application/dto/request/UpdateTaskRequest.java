package com.nsteuerberg.ToDo.application.dto.request;

public record UpdateTaskRequest (
        String title,
        String description,
        Boolean completed
) {
}
