package com.andreiromila.pricing.infrastructure.rest.dto;

import com.andreiromila.pricing.domain.model.Price;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Rest response Dto for price information
 *
 * @param priceId   Price list identifier
 * @param productId Identifier of the specific product.
 * @param brandId   Identifier of the group brand (e.g., 1 for ZARA).
 * @param startDate Start of the period during which the price rate is applicable.
 * @param endDate   End of the period during which the price rate is applicable.
 * @param price     Final sale price value.
 * @param currency  ISO currency code (e.g., EUR).
 */
@Schema(description = "Successful price retrieval response")
public record PriceResponse(

        @Schema(description = "Unique identifier for the applied price list", example = "1")
        Long priceId,

        @Schema(description = "Product identifier", example = "35455")
        Long productId,

        @Schema(description = "Brand/Chain identifier", example = "1")
        Integer brandId,

        @Schema(description = "The beginning of the period the price is valid", example = "2020-06-14T00:00:00")
        LocalDateTime startDate,

        @Schema(description = "The end of the period the price is valid", example = "2020-12-31T23:59:59")
        LocalDateTime endDate,

        @Schema(description = "Final price value to be applied", example = "35.50")
        BigDecimal price,

        @Schema(description = "ISO currency code", example = "EUR")
        String currency
) {

    /**
     * Mapper from domain price to Rest Dto
     *
     * @param price The base domain price
     * @return A new PriceResponse object with data mapped from the domain
     */
    public static PriceResponse fromDomain(Price price) {
        return new PriceResponse(
                price.priceId(),
                price.productId(),
                price.brandId(),
                price.startDate(),
                price.endDate(),
                price.amount(),
                price.currency()
        );
    }
}
