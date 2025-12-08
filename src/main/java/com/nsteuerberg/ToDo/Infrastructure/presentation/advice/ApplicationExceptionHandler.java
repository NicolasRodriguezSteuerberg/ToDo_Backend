package com.nsteuerberg.ToDo.Infrastructure.presentation.advice;

import com.nsteuerberg.ToDo.application.exceptions.ResourceNotFoundException;
import com.nsteuerberg.ToDo.Infrastructure.presentation.ApiExceptionResponse;
import com.nsteuerberg.ToDo.application.exceptions.TaskAccessDeniedException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(ApplicationExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiExceptionResponse handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest http) {
        logger.warn("Resource not found exception at {}: {}", http.getRequestURI(), ex.getMessage());
        return new ApiExceptionResponse(
                "NOT_FOUND",
                ex.getMessage()
        );
    }

    @ExceptionHandler(TaskAccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiExceptionResponse handleTaskAccessDeniedException(TaskAccessDeniedException ex, HttpServletRequest http) {
        logger.warn("Task access denied exception at {}: {}", http.getRequestURI(), ex.getMessage());
        return new ApiExceptionResponse(
                "ACCESS_DENIED",
                ex.getMessage()
        );
    }
}
