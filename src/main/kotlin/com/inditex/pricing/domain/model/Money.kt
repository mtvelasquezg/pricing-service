package com.inditex.pricing.domain.model

import java.math.BigDecimal
import java.math.RoundingMode

data class Money(
    val amount: BigDecimal,
    val currency: CurrencyCode,
) {
    init {
        require(amount >= BigDecimal.ZERO) { "amount must be non-negative." }
        require(amount.scale() <= 2) { "amount must have at most two decimal places." }
    }

    companion object {
        fun of(
            rawAmount: BigDecimal,
            currency: CurrencyCode,
        ): Money = Money(rawAmount.setScale(2, RoundingMode.HALF_UP), currency)
    }

    override fun toString(): String = "$amount $currency"
}
