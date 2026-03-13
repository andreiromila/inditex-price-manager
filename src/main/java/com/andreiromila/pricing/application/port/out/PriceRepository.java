package com.andreiromila.pricing.application.port.out;

import com.andreiromila.pricing.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceRepository {

    /**
     * Retrieves the applicable price for a specific brand and product at a given point in time.
     * In case of multiple overlapping price ranges, the implementation must ensure that
     * the one with the highest priority is returned.
     *
     * @param brandId   Identifier of the group brand (e.g., 1 for ZARA).
     * @param productId Identifier of the specific product.
     * @param date      The date-time reference to check price validity.
     * @return An {@link Optional} containing the applicable price, or empty if no price exists
     * for the provided criteria.
     */
    Optional<Price> findApplicablePrice(Integer brandId, Long productId, LocalDateTime date);

}
