package com.andreiromila.pricing.infrastructure.rest.dto;

/**
 * The validation error for a specific field
 *
 * @param field   The field name
 * @param message The details for the field
 */
public record ValidationError(
        String field,
        String message
) {
}
