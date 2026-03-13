package com.andreiromila.pricing.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents the price applicable to a specific product and brand within a date range.
 * <p>
 * This model is the core representation of pricing logic, independent of persistence
 * or external delivery mechanisms.
 *
 * @param priceId   Unique identifier of the price rate (originally price_list).
 * @param brandId   Identifier of the group brand (e.g., 1 for ZARA).
 * @param productId Identifier of the specific product.
 * @param startDate Start of the period during which the price rate is applicable.
 * @param endDate   End of the period during which the price rate is applicable.
 * @param priority  Disambiguator for price application. Higher values take precedence
 *                  when date ranges overlap.
 * @param amount    Final sale price value.
 * @param currency  ISO currency code (e.g., EUR).
 */
public record Price(
        Long priceId,
        Integer brandId,
        Long productId,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Integer priority,
        BigDecimal amount,
        String currency
) {
}
