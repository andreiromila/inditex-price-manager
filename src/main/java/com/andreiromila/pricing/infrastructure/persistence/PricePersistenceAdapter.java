package com.andreiromila.pricing.infrastructure.persistence;

import com.andreiromila.pricing.application.port.out.PriceRepository;
import com.andreiromila.pricing.domain.model.Price;
import com.andreiromila.pricing.infrastructure.persistence.entity.PriceEntity;
import com.andreiromila.pricing.infrastructure.persistence.repository.SpringDataPriceRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Hexagonal adapter for persistence.
 * Implements the output port defined in the application layer.
 */
@Component
public class PricePersistenceAdapter implements PriceRepository {

    private final SpringDataPriceRepository springPriceRepository;

    public PricePersistenceAdapter(SpringDataPriceRepository springPriceRepository) {
        this.springPriceRepository = springPriceRepository;
    }

    @Override
    public Optional<Price> findApplicablePrice(Integer brandId, Long productId, LocalDateTime date) {
        return springPriceRepository.findApplicablePrice(brandId, productId, date)
                .map(PriceEntity::toDomain);
    }
}
