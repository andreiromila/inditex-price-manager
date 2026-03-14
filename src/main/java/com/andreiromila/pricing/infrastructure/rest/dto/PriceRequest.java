package com.andreiromila.pricing.infrastructure.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * Rest request dto to encapsulate query params
 *
 * @param brandId         Identifier of the group brand (e.g., 1 for ZARA).
 * @param productId       Identifier of the specific product.
 * @param applicationDate The date time to search for
 */
public record PriceRequest(

        @Schema(description = "Identifier of the group brand", example = "1")
        @NotNull(message = "Brand id is mandatory")
        @Positive(message = "Brand id must be a positive number")
        Integer brandId,

        @Schema(description = "Identifier of the specific product", example = "35455")
        @NotNull(message = "Product id is mandatory")
        @Positive(message = "Product id must be a positive number")
        Long productId,

        @Schema(description = "The application date time to search for", example = "2020-06-14-10.00.00", type = "string")
        @NotNull(message = "Application date is mandatory")
        @DateTimeFormat(pattern = "yyyy-MM-dd-HH.mm.ss")
        LocalDateTime applicationDate
) {
}
