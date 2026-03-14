package com.andreiromila.pricing.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI priceManagerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("E-Commerce Price Manager Api")
                        .version("1.0")
                        .description("Service to calculate applicable product prices based on priority and dates.")
                        .contact(new Contact().name("Andrei Romila").email("contacto@andreiromila.com")));
    }

}
