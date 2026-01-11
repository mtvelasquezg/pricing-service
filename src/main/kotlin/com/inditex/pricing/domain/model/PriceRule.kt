package com.inditex.pricing.domain.model

import java.time.LocalDateTime

data class PriceRule (
    val priceListId: PriceListId,
    val brandId: BrandId,
    val productId: ProductId,
    val timeRange: TimeRange,
    val priority: Int,
    val money: Money
) {
    init {
        require(priority >= 0) { "priority must be zero or positive" }
    }

    fun appliesAt(moment: LocalDateTime): Boolean =
        timeRange.contains(moment)
}