package com.nsteuerberg.ToDo.domain.exceptions;

public class InvalidCreateException extends RuntimeException {
    public InvalidCreateException(String message) {
        super(message);
    }
}
