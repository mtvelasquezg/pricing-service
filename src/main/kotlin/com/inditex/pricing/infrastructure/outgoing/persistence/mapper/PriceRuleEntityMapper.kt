package com.inditex.pricing.infrastructure.outgoing.persistence.mapper

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.CurrencyCode
import com.inditex.pricing.domain.model.Money
import com.inditex.pricing.domain.model.PriceListId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.model.TimeRange
import com.inditex.pricing.infrastructure.outgoing.persistence.entity.PriceRuleEntity

object PriceRuleEntityMapper {
    fun toDomain(entity: PriceRuleEntity): PriceRule =
        PriceRule(
            brandId = BrandId(entity.brandId),
            productId = ProductId(entity.productId),
            priceListId = PriceListId(entity.priceList),
            priority = entity.priority,
            timeRange =
                TimeRange(
                    start = entity.startDate,
                    end = entity.endDate,
                ),
            money = Money.of(entity.price, CurrencyCode.of(entity.curr)),
        )
}
