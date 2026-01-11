package com.inditex.pricing.domain.ports.input

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import java.time.LocalDateTime

interface GetApplicablePriceUseCase {

    fun getApplicablePrice(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime,
    ): PriceRule
}