package com.inditex.pricing.domain.model

@JvmInline
value class PriceListId(val value: Long) {
    init {
        require(value > 0) { "priceListId must be a positive number." }
    }

    override fun toString(): String = value.toString()
}
