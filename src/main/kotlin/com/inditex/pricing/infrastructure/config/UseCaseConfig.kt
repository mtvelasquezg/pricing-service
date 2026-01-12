package com.inditex.pricing.infrastructure.config

import com.inditex.pricing.application.usecase.GetApplicablePriceService
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import com.inditex.pricing.domain.service.PriceSelectionPort
import com.inditex.pricing.domain.service.PriceSelectionService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UseCaseConfig {

    @Bean
    fun priceSelectionService(): PriceSelectionPort =
        PriceSelectionService()

    @Bean
    fun getApplicablePriceUseCase(
        priceRuleRepository: PriceRuleRepository,
        priceSelectionService: PriceSelectionPort
    ): GetApplicablePriceService =
        GetApplicablePriceService(priceRuleRepository, priceSelectionService)
}
