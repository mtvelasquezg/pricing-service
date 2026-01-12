package com.inditex.pricing.domain.exceptions

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.ProductId
import java.time.LocalDateTime

class PriceNotFoundException(
    brandId: BrandId,
    productId: ProductId,
    applicationDate: LocalDateTime,
) : RuntimeException(
        "No price found for brandId=$brandId, productId=$productId at applicationDate=$applicationDate",
    )
