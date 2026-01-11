package com.inditex.pricing.domain.ports.input

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId

interface GetApplicablePriceUseCase {

    fun getApplicablePrice(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: String,
    ): PriceRule
}