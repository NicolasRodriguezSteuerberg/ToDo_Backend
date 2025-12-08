package com.nsteuerberg.ToDo.application.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "CreateTaskRequest",
        description = "Cuerpo de la tarea a crear",
        contentMediaType = "application/json"
)
public record CreateTaskRequest(
        @Schema(
                description = "Título de la tarea",
                example = "Hacer tests"
        )
        String title,
        @Schema(
                description = "Descripción de la tarea (opcional)",
                example = "Diseñar y implementar tests unitaris para la comprobacion de la lógica del programa"
        )
        String description
) {
}
