package com.inditex.pricing.application.usecase

import com.inditex.pricing.application.dto.GetApplicablePriceQuery
import com.inditex.pricing.domain.exceptions.PriceNotFoundException
import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.ports.input.GetApplicablePriceUseCase
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import java.time.LocalDateTime

class GetApplicablePriceService(
    private val priceRuleRepository: PriceRuleRepository
) : GetApplicablePriceUseCase {
    fun execute(query: GetApplicablePriceQuery): PriceRule =
        getOrThrow(BrandId(query.brandId), ProductId(query.productId), query.applicationDate)

    override fun getApplicablePrice(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime
    ): PriceRule =
        getOrThrow(brandId, productId, applicationDate)

    private fun getOrThrow(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime
    ): PriceRule =
        priceRuleRepository.findTopApplicablePriceRule(brandId, productId, applicationDate)
            ?: throw PriceNotFoundException(brandId, productId, applicationDate)
}
