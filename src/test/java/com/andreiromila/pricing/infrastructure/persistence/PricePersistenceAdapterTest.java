package com.andreiromila.pricing.infrastructure.persistence;

import com.andreiromila.pricing.domain.model.Price;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

@DataJdbcTest
@Import(PricePersistenceAdapter.class)
class PricePersistenceAdapterTest {

    @Autowired
    PricePersistenceAdapter repository;

    Integer brandId = 1;
    Long productId = 35455L;

    /**
     * Data source for the 5 requirements:
     * 1. 10:00 day 14 -> Price List 1 (35.50)
     * 2. 16:00 day 14 -> Price List 2 (25.45)
     * 3. 21:00 day 14 -> Price List 1 (35.50)
     * 4. 10:00 day 15 -> Price List 3 (30.50)
     * 5. 21:00 day 16 -> Price List 4 (38.95)
     */
    static Stream<Arguments> requirementTestCases() {
        return Stream.of(
                arguments(LocalDateTime.of(2020, 6, 14, 10, 0, 0), 1L, new BigDecimal("35.50")),
                arguments(LocalDateTime.of(2020, 6, 14, 16, 0, 0), 2L, new BigDecimal("25.45")),
                arguments(LocalDateTime.of(2020, 6, 14, 21, 0, 0), 1L, new BigDecimal("35.50")),
                arguments(LocalDateTime.of(2020, 6, 15, 10, 0, 0), 3L, new BigDecimal("30.50")),
                arguments(LocalDateTime.of(2020, 6, 16, 21, 0, 0), 4L, new BigDecimal("38.95"))
        );
    }

    @ParameterizedTest(name = "Test {index}: Request at {0} should return price {2}")
    @MethodSource("requirementTestCases")
    void findApplicablePrice_requirementTestCase(LocalDateTime date, Long expectedPriceId, BigDecimal expectedPrice) {
        // When
        Optional<Price> result = repository.findApplicablePrice(brandId, productId, date);

        assertThat(result).isPresent();
        assertThat(result.get().priceId()).isEqualTo(expectedPriceId);
        assertThat(result.get().amount()).isEqualTo(expectedPrice);
    }

    @Test
    void findApplicablePrice_whenNoMatch_shouldReturnEmpty() {
        LocalDateTime date = LocalDateTime.of(2026, 1, 1, 0, 0);

        Optional<Price> result = repository.findApplicablePrice(brandId, productId, date);

        assertThat(result).isEmpty();
    }
}