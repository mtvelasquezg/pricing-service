package com.inditex.pricing.domain.ports.output

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import java.time.LocalDateTime

interface PriceRuleRepository {

    /**
     * Returns the applicable PriceRule with the highest priority for the given moment, if any.
     */
    fun findTopApplicablePriceRule(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime,
    ): PriceRule?
}