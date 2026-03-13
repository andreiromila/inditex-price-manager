package com.andreiromila.pricing.infrastructure.rest;

import com.andreiromila.pricing.application.port.in.FindPriceUseCase;
import com.andreiromila.pricing.domain.model.Price;
import com.andreiromila.pricing.infrastructure.rest.dto.PriceRequest;
import com.andreiromila.pricing.infrastructure.rest.dto.PriceResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/prices")
public class PriceController {

    private final FindPriceUseCase findPriceUseCase;

    public PriceController(FindPriceUseCase findPriceUseCase) {
        this.findPriceUseCase = findPriceUseCase;
    }

    @GetMapping
    public ResponseEntity<PriceResponse> findPrice(@Valid PriceRequest request) {
        
        Price price = findPriceUseCase.execute(
                request.brandId(),
                request.productId(),
                request.applicationDate()
        );

        return ResponseEntity.ok(PriceResponse.fromDomain(price));
    }
}
