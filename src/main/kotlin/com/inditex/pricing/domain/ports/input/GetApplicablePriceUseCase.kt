package com.inditex.pricing.domain.ports.input

import com.inditex.pricing.domain.model.PriceRule

interface GetApplicablePriceUseCase {

    fun getApplicablePrice(query: GetApplicablePriceQuery): PriceRule
}
