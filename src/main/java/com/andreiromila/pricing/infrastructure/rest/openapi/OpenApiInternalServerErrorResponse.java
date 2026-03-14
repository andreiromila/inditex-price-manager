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
        responseCode = "500",
        description = "Internal server error.",
        content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ErrorDetails.class),
                examples = @ExampleObject(
                        name = "Server Error Example",
                        value = """
                                {
                                  "code": "INTERNAL_SERVER_ERROR",
                                  "message": "An unexpected error occurred. Please contact technical support.",
                                  "path": "/api/v1/prices",
                                  "timestamp": "2026-03-14T10:49:00.7528626"
                                }
                                """
                )
        )
)
public @interface OpenApiInternalServerErrorResponse {
}
