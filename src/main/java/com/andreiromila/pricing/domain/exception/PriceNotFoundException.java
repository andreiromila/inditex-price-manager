package com.andreiromila.pricing.domain.exception;

import java.time.LocalDateTime;

/**
 * Domain exception indicating that no price rate was found for the given criteria.
 */
public class PriceNotFoundException extends RuntimeException {

    public PriceNotFoundException(Integer brandId, Long productId, LocalDateTime date) {
        super(String.format("Applicable price not found for brand [%d], product [%d] and date [%s]", brandId, productId, date));
    }

}
