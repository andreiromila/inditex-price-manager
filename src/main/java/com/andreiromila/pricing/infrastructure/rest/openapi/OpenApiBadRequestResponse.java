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
        responseCode = "400",
        description = "Invalid request parameters or failed validation.",
        content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = ErrorDetails.class),
                examples = @ExampleObject(
                        name = "Validation Error Example",
                        value = """
                                {
                                  "code": "INVALID_PARAMETER",
                                  "message": "One or more request parameters are invalid or missing.",
                                  "validations": [
                                    { "field": "brandId", "message": "Brand id must be a positive number" },
                                    { "field": "applicationDate", "message": "Application date is mandatory" }
                                  ],
                                  "path": "/api/v1/prices",
                                  "timestamp": "2026-03-14T10:47:00.7528626"
                                }
                                """
                )
        )
)
public @interface OpenApiBadRequestResponse {
}
