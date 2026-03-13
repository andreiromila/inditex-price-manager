package com.andreiromila.pricing.infrastructure.rest;

import com.andreiromila.pricing.application.port.in.FindPriceUseCase;
import com.andreiromila.pricing.domain.exception.PriceNotFoundException;
import com.andreiromila.pricing.domain.model.Price;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PriceController.class)
class PriceControllerValidationsTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    FindPriceUseCase findPriceUseCase;

    @Test
    void getPrice_whenValidRequest_returns200() throws Exception {
        Price mockPrice = new Price(1L, 1, 35455L, LocalDateTime.now(), LocalDateTime.now(), 0, new BigDecimal("35.50"), "EUR");
        when(findPriceUseCase.execute(eq(1), eq(35455L), any())).thenReturn(mockPrice);

        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(35.50));
    }

    @Test
    void getPrice_whenNotFound_returns404() throws Exception {
        when(findPriceUseCase.execute(any(), any(), any()))
                .thenThrow(new PriceNotFoundException(1, 35455L, LocalDateTime.now()));

        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("NOT_FOUND"));
    }

    @Test
    void getPrice_whenBrandIdMissing_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations", hasSize(1)))
                .andExpect(jsonPath("$.validations[0].field").value("brandId"))
                .andExpect(jsonPath("$.validations[0].message").value("Brand id is mandatory"));
    }

    @Test
    void getPrice_whenBrandIdNotNumeric_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "abc")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("brandId"))
                .andExpect(jsonPath("$.validations[0].message").value(containsString("Failed to convert")));
    }

    @Test
    void getPrice_whenBrandIdNegative_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "-1")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("brandId"))
                .andExpect(jsonPath("$.validations[0].message").value("Brand id must be a positive number"));
    }

    @Test
    void getPrice_whenProductIdMissing_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("productId"))
                .andExpect(jsonPath("$.validations[0].message").value("Product id is mandatory"));
    }

    @Test
    void getPrice_whenProductIdNotNumeric_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "abc")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("productId"))
                .andExpect(jsonPath("$.validations[0].message").value(containsString("Failed to convert")));
    }

    @Test
    void getPrice_whenProductIdNegative_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "-5")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("productId"))
                .andExpect(jsonPath("$.validations[0].message").value("Product id must be a positive number"));
    }

    @Test
    void getPrice_whenInvalidDate_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "invalid-date"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value("applicationDate"))
                .andExpect(jsonPath("$.validations[0].message").value(containsString("Failed to convert value")));
    }

    @Test
    void getPrice_whenDateMissing_returns400() throws Exception {
        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "35455"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("INVALID_PARAMETER"))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.message").value("One or more request parameters are invalid or missing."))
                .andExpect(jsonPath("$.validations[0].field").value(containsString("applicationDate")))
                .andExpect(jsonPath("$.validations[0].message").value("Application date is mandatory"));

    }

    @Test
    void getPrice_whenUnexpectedError_returns500() throws Exception {

        // Simulate a database connection exception or some fatal error
        when(findPriceUseCase.execute(any(), any(), any()))
                .thenThrow(new RuntimeException("Unexpected database failure..."));

        mockMvc.perform(get("/api/v1/prices")
                        .param("brandId", "1")
                        .param("productId", "35455")
                        .param("applicationDate", "2020-06-14-10.00.00"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value("INTERNAL_SERVER_ERROR"))
                .andExpect(jsonPath("$.message").value("An unexpected error occurred. Please contact technical support."));
    }
}