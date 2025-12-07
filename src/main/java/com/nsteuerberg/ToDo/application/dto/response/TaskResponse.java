package com.nsteuerberg.ToDo.application.dto.response;

public record TaskResponse(
        Long id,
        String title,
        String description,
        Boolean completed
) {
}
