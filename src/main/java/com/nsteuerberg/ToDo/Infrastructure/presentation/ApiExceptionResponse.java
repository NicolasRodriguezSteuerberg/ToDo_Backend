package com.nsteuerberg.ToDo.Infrastructure.presentation;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "ApiExceptionResponse",
        description = "Cuerpo que contiene la información de los errores",
        contentMediaType = "application/json"
)
public record ApiExceptionResponse(
    @Schema(
        description = "Error específico",
        examples = {"UPDATE_INVALID", "RESOURCE_NOT_FOUND"}
    )
    String error,
    @Schema(
        description = "Error específico",
        example = "Invalid update:: all fields are null"
    )
    String message
) {
}
