package com.inditex.pricing.domain.model

@JvmInline
value class BrandId(val value: Long) {
    init {
        require(value > 0) { "brandId must be a positive number." }
    }

    override fun toString(): String = value.toString()
}
