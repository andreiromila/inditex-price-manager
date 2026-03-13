package com.andreiromila.pricing.infrastructure.rest.dto;

import com.andreiromila.pricing.domain.model.Price;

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
public record PriceResponse(
        Long priceId,
        Long productId,
        Integer brandId,
        LocalDateTime startDate,
        LocalDateTime endDate,
        BigDecimal price,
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
