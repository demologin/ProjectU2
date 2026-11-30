package com.javarush.quest.exception;

import lombok.Getter;

/**
 * Base runtime exception for application-specific errors carrying an HTTP status code
 * and user-facing message.
 */
@Getter
@SuppressWarnings("unused")
public abstract class AppException extends RuntimeException {
    private final int httpStatus;
    private final String errorMessage;

    /**
     * Constructs an {@code AppException} with an HTTP status code and user-facing error message.
     *
     * @param httpStatus   the HTTP status code associated with this error
     * @param errorMessage the user-facing error message
     */
    public AppException(int httpStatus, String errorMessage) {
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
    }

    /**
     * Constructs an {@code AppException} with an internal detail message, HTTP status code,
     * and user-facing message.
     *
     * @param message      the internal exception detail message
     * @param httpStatus   the HTTP status code associated with this error
     * @param errorMessage the user-facing error message
     */
    public AppException(String message,
                        int httpStatus, String errorMessage) {
        super(message);
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
    }

    /**
     * Constructs an {@code AppException} with a root cause, HTTP status code, and user-facing
     * error message.
     *
     * @param cause        the underlying cause of the exception
     * @param httpStatus   the HTTP status code associated with this error
     * @param errorMessage the user-facing error message
     */
    public AppException(Throwable cause,
                        int httpStatus, String errorMessage) {
        super(cause);
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
    }

    /**
     * Constructs an {@code AppException} with a detail message, root cause, HTTP status code,
     * and user-facing message.
     *
     * @param message      the internal exception detail message
     * @param cause        the underlying cause of the exception
     * @param httpStatus   the HTTP status code associated with this error
     * @param errorMessage the user-facing error message
     */
    public AppException(String message, Throwable cause,
                        int httpStatus, String errorMessage) {
        super(message, cause);
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
    }
}
