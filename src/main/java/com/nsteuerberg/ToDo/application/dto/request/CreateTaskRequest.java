package com.nsteuerberg.ToDo.application.dto.request;

public record CreateTaskRequest(
        String title,
        String description
) {
}
