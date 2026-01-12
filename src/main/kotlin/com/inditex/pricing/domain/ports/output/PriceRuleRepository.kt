package com.inditex.pricing.domain.ports.output

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import java.time.LocalDateTime

interface PriceRuleRepository {

    /**
     * Returns all applicable PriceRules for the given moment.
     */
    fun findApplicablePriceRules(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime,
    ): List<PriceRule>
}
