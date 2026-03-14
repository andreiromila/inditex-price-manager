package com.andreiromila.pricing.infrastructure.config;

import com.andreiromila.pricing.application.port.in.FindPriceUseCase;
import com.andreiromila.pricing.application.port.out.PriceRepository;
import com.andreiromila.pricing.application.service.PriceService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public FindPriceUseCase findPriceUseCase(PriceRepository priceRepository) {
        return new PriceService(priceRepository);
    }

}
