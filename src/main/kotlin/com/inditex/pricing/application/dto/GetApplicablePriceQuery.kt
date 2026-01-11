package com.inditex.pricing.application.dto

import java.time.LocalDateTime

data class GetApplicablePriceQuery(
    val brandId: Long,
    val productId: Long,
    val applicationDate: LocalDateTime,
)