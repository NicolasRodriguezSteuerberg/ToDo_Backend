package com.nsteuerberg.ToDo.Infrastructure.presentation;

public record ApiExceptionResponse(
    String error,
    String message
) {
}
