package com.nsteuerberg.ToDo.Infrastructure.presentation.advice;

import com.nsteuerberg.ToDo.domain.exceptions.InvalidCreateException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidOperationException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidUpdateException;
import com.nsteuerberg.ToDo.Infrastructure.presentation.ApiExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DomainExceptionHandler {
    
    Logger logger = LoggerFactory.getLogger(DomainExceptionHandler.class);

    @ExceptionHandler(InvalidCreateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiExceptionResponse handleInvalidCreateException(InvalidCreateException ex, HttpServletRequest http) {
        logger.info("Create exception at {}: {}", http.getRequestURI(), ex.getMessage());
        return new ApiExceptionResponse(
                "CREATE_INVALID",
                ex.getMessage()
        );
    }

    @ExceptionHandler(InvalidUpdateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiExceptionResponse handleInvalidUpdateException(InvalidUpdateException ex, HttpServletRequest http) {
        logger.info("Update exception at {}: {}", http.getRequestURI(), ex.getMessage());
        return new ApiExceptionResponse(
                "UPDATE_INVALID",
                ex.getMessage()
        );
    }

    @ExceptionHandler(InvalidOperationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiExceptionResponse handleInvalidOperationException(InvalidOperationException ex, HttpServletRequest http) {
        logger.info("Operation exception at {}: {}", http.getRequestURI(), ex.getMessage());
        return new ApiExceptionResponse(
                "OPERATION_INVALID",
                ex.getMessage()
        );
    }
}
