package com.inditex.pricing.infrastructure.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {
    @Bean
    fun pricingOpenApi(): OpenAPI =
        OpenAPI().info(
            Info()
                .title("Pricing Service")
                .version("1.0.0")
                .description("Price query API for the Inditex technical assessment."),
        )
}
