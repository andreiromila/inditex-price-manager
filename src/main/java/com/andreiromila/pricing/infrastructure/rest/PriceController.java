package com.andreiromila.pricing.infrastructure.rest;

import com.andreiromila.pricing.application.port.in.FindPriceUseCase;
import com.andreiromila.pricing.domain.model.Price;
import com.andreiromila.pricing.infrastructure.rest.dto.PriceRequest;
import com.andreiromila.pricing.infrastructure.rest.dto.PriceResponse;
import com.andreiromila.pricing.infrastructure.rest.openapi.OpenApiBadRequestResponse;
import com.andreiromila.pricing.infrastructure.rest.openapi.OpenApiInternalServerErrorResponse;
import com.andreiromila.pricing.infrastructure.rest.openapi.OpenApiNotFoundResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/prices")
@Tag(name = "Prices API", description = "Operations related to price calculation and retrieval")
public class PriceController {

    private final FindPriceUseCase findPriceUseCase;

    public PriceController(FindPriceUseCase findPriceUseCase) {
        this.findPriceUseCase = findPriceUseCase;
    }

    @Operation(
            summary = "Get applicable price",
            description = """
                    Retrieves the applicable price for a specific product and brand at a given date.
                    In case of overlapping prices, the highest priority is applied.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Applicable price found successfully.",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = PriceResponse.class),
                    examples = @ExampleObject(
                            name = "Success Response",
                            value = """
                                    {
                                      "priceId": 1,
                                      "productId": 35455,
                                      "brandId": 1,
                                      "startDate": "2020-06-14T00:00:00",
                                      "endDate": "2020-12-31T23:59:59",
                                      "price": 35.50,
                                      "currency": "EUR"
                                    }
                                    """
                    )
            )
    )
    @OpenApiBadRequestResponse
    @OpenApiNotFoundResponse
    @OpenApiInternalServerErrorResponse
    @GetMapping
    public ResponseEntity<PriceResponse> findPrice(@Valid @ParameterObject PriceRequest request) {

        Price price = findPriceUseCase.execute(
                request.brandId(),
                request.productId(),
                request.applicationDate()
        );

        return ResponseEntity.ok(PriceResponse.fromDomain(price));
    }
}
