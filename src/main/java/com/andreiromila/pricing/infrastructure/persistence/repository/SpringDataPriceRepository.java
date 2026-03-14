package com.andreiromila.pricing.infrastructure.persistence.repository;

import com.andreiromila.pricing.infrastructure.persistence.entity.PriceEntity;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface SpringDataPriceRepository extends Repository<PriceEntity, Long> {

    /**
     * Optimized SQL query to find the applicable price list.
     * Solves the priority requirement directly at the database level.
     */
    @Query("""
                SELECT * FROM prices
                WHERE brand_id = :brandId
                  AND product_id = :productId
                  AND :date BETWEEN start_date AND end_date
                ORDER BY priority DESC
                LIMIT 1
            """)
    Optional<PriceEntity> findApplicablePrice(@Param("brandId") Integer brandId,
                                              @Param("productId") Long productId,
                                              @Param("date") LocalDateTime date);
}
