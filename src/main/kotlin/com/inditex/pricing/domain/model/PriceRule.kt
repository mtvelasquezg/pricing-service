package com.inditex.pricing.domain.model

import java.time.LocalDateTime

data class PriceRule (
    val brandId: BrandId,
    val productId: ProductId,
    val priceListId: PriceListId,
    val priority: Int,
    val timeRange: TimeRange,
    val money: Money
) {
    init {
        require(priority >= 0) { "priority must be zero or positive" }
    }

    fun appliesAt(moment: LocalDateTime): Boolean =
        timeRange.contains(moment)
}