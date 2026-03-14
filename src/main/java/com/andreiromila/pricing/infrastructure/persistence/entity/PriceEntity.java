package com.andreiromila.pricing.infrastructure.persistence.entity;

import com.andreiromila.pricing.domain.model.Price;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Database entity mapping for the PRICES table.
 * Focused on Spring Data JDBC requirements.
 *
 * @param priceId   Unique identifier of the price rate (originally price_list).
 * @param brandId   Identifier of the group brand (e.g., 1 for ZARA).
 * @param productId Identifier of the specific product.
 * @param startDate Start of the period during which the price rate is applicable.
 * @param endDate   End of the period during which the price rate is applicable.
 * @param priority  Disambiguator for price application. Higher values take precedence
 *                  when date ranges overlap.
 * @param price     Final sale price value.
 * @param currency  ISO currency code (e.g., EUR).
 */
@Table("prices")
public record PriceEntity(
        @Id
        Long priceId,
        Integer brandId,
        Long productId,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Integer priority,
        BigDecimal price,
        String currency) {

    /**
     * Maps the database entity to the pure domain model.
     *
     * @return {@link Price} domain object.
     */
    public Price toDomain() {
        return new Price(
                this.priceId,
                this.brandId,
                this.productId,
                this.startDate,
                this.endDate,
                this.priority,
                this.price,
                this.currency
        );
    }
}
