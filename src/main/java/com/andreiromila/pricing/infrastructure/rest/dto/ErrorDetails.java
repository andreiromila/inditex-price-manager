package com.andreiromila.pricing.infrastructure.rest.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Error details dto for exception response
 *
 * @param code        The code of the error
 * @param message     A detailed message of what happened
 * @param validations The list of validation errors
 * @param path        The path where the error occurred
 * @param timestamp   The timestamp that the error occurred
 */
public record ErrorDetails(
        String code,
        String message,
        List<ValidationError> validations,
        String path,
        LocalDateTime timestamp
) {

    public ErrorDetails(String code, String message, String path, LocalDateTime timestamp) {
        this(code, message, List.of(), path, timestamp);
    }

}
