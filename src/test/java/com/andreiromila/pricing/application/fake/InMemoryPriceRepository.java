package com.andreiromila.pricing.application.fake;

import com.andreiromila.pricing.application.port.out.PriceRepository;
import com.andreiromila.pricing.domain.model.Price;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class InMemoryPriceRepository implements PriceRepository {

    private final List<Price> priceList = new ArrayList<>();

    public void addPrice(Price price) {
        priceList.add(price);
    }

    @Override
    public Optional<Price> findApplicablePrice(Integer brandId, Long productId, LocalDateTime date) {
        return priceList.stream()
                .filter(price -> price.brandId().equals(brandId))
                .filter(price -> price.productId().equals(productId))
                .filter(price -> ! price.startDate().isAfter(date))
                .filter(price -> ! price.endDate().isBefore(date))
                .max(Comparator.comparingInt(Price::priority));
    }
}
