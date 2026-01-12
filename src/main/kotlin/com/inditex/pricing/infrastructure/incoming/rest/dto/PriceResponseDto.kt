package com.inditex.pricing.infrastructure.incoming.rest.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class PriceResponseDto(
    val productId: Long,
    val brandId: Long,
    val priceListId: Long,
    val startDate: LocalDateTime,
    val endDate: LocalDateTime,
    val price: BigDecimal,
    val currency: String,
)
