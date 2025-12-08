package com.nsteuerberg.ToDo.application.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "TaskResponse", description = "Información de la tarea", contentMediaType = "application/json")
public record TaskResponse(
        @Schema(description = "ID de la tarea", example = "1")
        Long id,
        @Schema(description = "Título de la tarea", example = "Generar tests")
        String title,
        @Schema(description = "Descripción de la tarea", example = "Crear tests unitarios para el comprobamiento del dominio y de aplicación")
        String description,
        @Schema(description = "El estado de la tarea", example = "false")
        Boolean completed
) {
}
