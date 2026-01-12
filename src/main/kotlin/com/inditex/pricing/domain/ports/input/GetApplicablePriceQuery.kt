package com.inditex.pricing.domain.ports.input

import java.time.LocalDateTime

data class GetApplicablePriceQuery(
    val brandId: Long,
    val productId: Long,
    val applicationDate: LocalDateTime,
)
