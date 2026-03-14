package com.andreiromila.pricing.integration;

import com.andreiromila.pricing.infrastructure.rest.dto.ErrorDetails;
import com.andreiromila.pricing.infrastructure.rest.dto.PriceResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class PriceIntegrationTest {

    static final String API_URL = "/api/v1/prices";

    @Autowired
    TestRestTemplate restTemplate;

    /**
     * Official requirements mapping:
     * Case 1: day 14th at 10:00 -> 35.50
     * Case 2: day 14th at 16:00 -> 25.45
     * Case 3: day 14th at 21:00 -> 35.50
     * Case 4: day 15th at 10:00 -> 30.50
     * Case 5: day 16th at 21:00 -> 38.95
     */
    static Stream<Arguments> officialRequirementTestCases() {
        return Stream.of(
                arguments("2020-06-14-10.00.00", "35.50"),
                arguments("2020-06-14-16.00.00", "25.45"),
                arguments("2020-06-14-21.00.00", "35.50"),
                arguments("2020-06-15-10.00.00", "30.50"),
                arguments("2020-06-16-21.00.00", "38.95")
        );
    }

    @ParameterizedTest(name = "Test {index}: Request at {0} -> Expected Price: {1} EUR")
    @MethodSource("officialRequirementTestCases")
    void getPrice_shouldReturnCorrectPriceForOfficialCases(String applicationDate, String expectedPrice) {
        // Given
        String url = UriComponentsBuilder.fromPath(API_URL)
                .queryParam("brandId", 1)
                .queryParam("productId", 35455)
                .queryParam("applicationDate", applicationDate)
                .toUriString();

        // When
        ResponseEntity<PriceResponse> response = restTemplate.getForEntity(url, PriceResponse.class);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().priceId()).isNotNull();
        assertThat(response.getBody().price()).isEqualByComparingTo(expectedPrice);
        assertThat(response.getBody().brandId()).isEqualTo(1);
        assertThat(response.getBody().productId()).isEqualTo(35455L);
    }

    @Test
    void getPrice_whenNoMatch_shouldReturn404() {
        // Given
        String url = UriComponentsBuilder.fromPath(API_URL)
                .queryParam("brandId", 1)
                .queryParam("productId", 35455)
                .queryParam("applicationDate", "2026-01-01-00.00.00")
                .toUriString();

        // When
        ResponseEntity<ErrorDetails> response = restTemplate.getForEntity(url, ErrorDetails.class);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("NOT_FOUND");
        assertThat(response.getBody().path()).isEqualTo(API_URL);
    }
}
