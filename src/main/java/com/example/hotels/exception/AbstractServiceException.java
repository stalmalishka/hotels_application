package com.example.hotels.exception;

import com.example.hotels.enums.ErrorType;

public class AbstractServiceException extends RuntimeException {

    private final ErrorType errorType;

    protected AbstractServiceException(String message, ErrorType errorType) {
        super(message);
        this.errorType = errorType;
    }

    protected AbstractServiceException(String message, Throwable cause, ErrorType errorType) {
        super(message, cause);
        this.errorType = errorType;
    }

    public final ErrorType getErrorType() {
        return errorType;
    }
}
