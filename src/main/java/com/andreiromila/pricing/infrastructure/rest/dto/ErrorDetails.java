package com.andreiromila.pricing.infrastructure.rest.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Error details dto for exception response
 *
 * @param code        The code of the error
 * @param message     A detailed message of what happened
 * @param validations The list of validation errors
 * @param path        The path where the error occurred
 * @param timestamp   The timestamp when the error occurred
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Structured error response for Api exceptions")
public record ErrorDetails(

        @Schema(description = "Business error code", example = "NOT_FOUND")
        String code,

        @Schema(description = "Human-readable error description", example = "One or more request parameters are invalid or missing.")
        String message,

        @Schema(description = "Detailed list of field validation failures")
        List<ValidationError> validations,

        @Schema(description = "The path where the error occurred", example = "/api/v1/prices")
        String path,

        @Schema(description = "The timestamp when the error occurred", example = "2026-03-14T07:30:25.7528626")
        LocalDateTime timestamp
) {

    public ErrorDetails(String code, String message, String path, LocalDateTime timestamp) {
        this(code, message, null, path, timestamp);
    }

}
