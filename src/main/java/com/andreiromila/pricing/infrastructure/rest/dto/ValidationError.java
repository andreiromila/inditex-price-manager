package com.andreiromila.pricing.infrastructure.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * The validation error for a specific field
 *
 * @param field   The field name
 * @param message The details for the field
 */
@Schema(description = "Detail of a specific field validation failure")
public record ValidationError(

        @Schema(description = "The name of the field that failed validation", example = "applicationDate")
        String field,

        @Schema(description = "Description of the validation rule that was violated", example = "Brand id must be a positive number")
        String message
) {
}
