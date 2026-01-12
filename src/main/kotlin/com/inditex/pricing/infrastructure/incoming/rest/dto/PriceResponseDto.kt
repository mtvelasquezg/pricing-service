package com.inditex.pricing.infrastructure.incoming.rest.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.math.BigDecimal
import java.time.LocalDateTime

data class PriceResponseDto(
    @Schema(example = "35455")
    val productId: Long,
    @Schema(example = "1")
    val brandId: Long,
    @Schema(example = "1")
    val priceListId: Long,
    @Schema(example = "2020-06-14T00:00:00")
    val startDate: LocalDateTime,
    @Schema(example = "2020-12-31T23:59:59")
    val endDate: LocalDateTime,
    @Schema(example = "35.50")
    val price: BigDecimal,
    @Schema(example = "EUR")
    val currency: String,
)
