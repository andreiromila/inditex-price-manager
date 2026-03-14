package com.andreiromila.pricing.application.service;

import com.andreiromila.pricing.application.fake.InMemoryPriceRepository;
import com.andreiromila.pricing.application.port.out.PriceRepository;
import com.andreiromila.pricing.domain.exception.PriceNotFoundException;
import com.andreiromila.pricing.domain.model.Price;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriceServiceTest {

    InMemoryPriceRepository priceRepository;
    PriceService priceService;

    Integer brandId = 1;
    Long productId = 35455L;

    @BeforeEach
    void setUp() {
        priceRepository = new InMemoryPriceRepository();

        LocalDateTime date = LocalDateTime.of(2020, 6, 14, 16, 0);

        priceRepository.addPrice(new Price(1L, brandId, productId, date.minusDays(1), date.plusDays(1), 0, new BigDecimal("35.50"), "EUR"));
        priceRepository.addPrice(new Price(2L, brandId, productId, date.minusHours(1), date.plusHours(1), 1, new BigDecimal("25.45"), "EUR"));

        priceService = new PriceService(priceRepository);
    }

    @Test
    void execute_whenMultiplePricesOverlap_shouldReturnHighestPriority() {
        // Given
        LocalDateTime date = LocalDateTime.of(2020, 6, 14, 16, 0);

        // When
        Price result = priceService.execute(brandId, productId, date);

        // Then
        assertThat(result.priority()).isEqualTo(1);
        assertThat(result.amount()).isEqualTo(new BigDecimal("25.45"));
    }

    @Test
    void execute_withoutApplicablePrice_throwsPriceNotFoundException() {

        // Given
        LocalDateTime date = LocalDateTime.of(2026, 6, 14, 16, 0);

        assertThatThrownBy(() -> priceService.execute(1, 1L, LocalDateTime.now()))
                .isInstanceOf(PriceNotFoundException.class)
                .hasMessageContaining("Applicable price not found");

    }
}