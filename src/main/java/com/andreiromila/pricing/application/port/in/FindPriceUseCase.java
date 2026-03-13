package com.andreiromila.pricing.application.port.in;

import com.andreiromila.pricing.domain.model.Price;

import java.time.LocalDateTime;

/**
 * Input port for finding the applicable price rate.
 * <p>
 * This use case orchestrates the logic to determine which price should be applied
 * to a product based on the brand and a specific application date.
 */
public interface FindPriceUseCase {

    /**
     * Executes the search for the applicable price.
     *
     * @param brandId   Identifier of the group brand.
     * @param productId Identifier of the specific product.
     * @param date      The application date-time to evaluate.
     * @return The {@link Price} determined by the business rules (highest priority within range).
     * @throws com.andreiromila.pricing.domain.exception.PriceNotFoundException if no applicable price list is found for the given parameters.
     */
    Price execute(Integer brandId, Long productId, LocalDateTime date);

}
