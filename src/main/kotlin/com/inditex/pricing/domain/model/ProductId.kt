package com.inditex.pricing.domain.model

@JvmInline
value class ProductId(val value: Long) {
    init {
        require(value > 0) { "productId must be a positive number." }
    }

    override fun toString(): String = value.toString()
}
