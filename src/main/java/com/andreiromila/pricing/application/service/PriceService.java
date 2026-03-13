package com.andreiromila.pricing.application.service;

import com.andreiromila.pricing.application.port.in.FindPriceUseCase;
import com.andreiromila.pricing.application.port.out.PriceRepository;
import com.andreiromila.pricing.domain.exception.PriceNotFoundException;
import com.andreiromila.pricing.domain.model.Price;

import java.time.LocalDateTime;

public class PriceService implements FindPriceUseCase {

    private final PriceRepository priceRepository;

    public PriceService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    @Override
    public Price execute(Integer brandId, Long productId, LocalDateTime date) {
        return priceRepository.findApplicablePrice(brandId, productId, date)
                .orElseThrow(() -> new PriceNotFoundException(brandId, productId, date));
    }
}
