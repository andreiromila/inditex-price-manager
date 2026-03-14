package com.andreiromila.pricing.infrastructure.rest.openapi;

import com.andreiromila.pricing.infrastructure.rest.dto.ErrorDetails;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@ApiResponse(
        responseCode = "404",
        description = "No price found matching the criteria.",
        content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ErrorDetails.class),
                examples = @ExampleObject(
                        name = "Not Found Example",
                        value = """
                                {
                                  "code": "NOT_FOUND",
                                  "message": "Applicable price not found for brand [1], product [35455] and date [2026-01-01T00:00:00]",
                                  "path": "/api/v1/prices",
                                  "timestamp": "2026-03-14T10:48:00.7528626"
                                }
                                """
                )
        )
)
public @interface OpenApiNotFoundResponse {
}
