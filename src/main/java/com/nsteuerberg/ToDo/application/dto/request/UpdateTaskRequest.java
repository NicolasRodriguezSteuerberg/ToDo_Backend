package com.nsteuerberg.ToDo.application.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "UpdateTaskRequest",
        description = "Cuerpo de la tarea a modificar, se tiene que tener uno de los campos como mínimo",
        contentMediaType = "application/json"
)
public record UpdateTaskRequest (
        @Schema(
            description = "Título de la tarea (opcional)",
            example = "Hacer tests"
        )
        String title,
        @Schema(
            description = "Descripción de la tarea (opcinal)",
            example = "Diseñar y implementar tests unitaris para la comprobacion de la lógica del programa"
        )
        String description,
        @Schema(
            description = "Estado de la tarea (opcional)",
            example = "true"
        )
        Boolean completed
) {
}
