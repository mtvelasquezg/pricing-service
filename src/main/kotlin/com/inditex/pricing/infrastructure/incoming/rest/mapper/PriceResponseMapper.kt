package com.inditex.pricing.infrastructure.incoming.rest.mapper

import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.infrastructure.incoming.rest.dto.PriceResponseDto

object PriceResponseMapper {

    fun toDto(rule: PriceRule): PriceResponseDto =
        PriceResponseDto(
            productId = rule.productId.value,
            brandId = rule.brandId.value,
            priceListId = rule.priceListId.value,
            startDate = rule.timeRange.start,
            endDate = rule.timeRange.end,
            price = rule.money.amount,
            currency = rule.money.currency.value
        )
}
