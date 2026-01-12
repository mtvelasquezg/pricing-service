package com.inditex.pricing.application.usecase

import com.inditex.pricing.domain.exceptions.PriceNotFoundException
import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.ports.input.GetApplicablePriceQuery
import com.inditex.pricing.domain.ports.input.GetApplicablePriceUseCase
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import com.inditex.pricing.domain.service.PriceSelectionPort

class GetApplicablePriceService(
    private val priceRuleRepository: PriceRuleRepository,
    private val priceSelectionService: PriceSelectionPort,
) : GetApplicablePriceUseCase {
    override fun getApplicablePrice(query: GetApplicablePriceQuery): PriceRule {
        val brandId = BrandId(query.brandId)
        val productId = ProductId(query.productId)

        return priceSelectionService.selectApplicable(
            priceRuleRepository.findApplicablePriceRules(brandId, productId, query.applicationDate),
            query.applicationDate,
        ) ?: throw PriceNotFoundException(brandId, productId, query.applicationDate)
    }
}
