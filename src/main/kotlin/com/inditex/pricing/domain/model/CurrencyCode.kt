package com.inditex.pricing.domain.model

@JvmInline
value class CurrencyCode private constructor(val value: String) {

    companion object {
        private val ISO_4217 = Regex("^[A-Z]{3}$")

        fun of(raw: String): CurrencyCode {
            val normalized = raw.trim().uppercase()
            require(ISO_4217.matches(normalized)) { "currencyCode must be a valid ISO 4217 code." }
            return CurrencyCode(normalized)
        }
    }

    override fun toString(): String = value
}
