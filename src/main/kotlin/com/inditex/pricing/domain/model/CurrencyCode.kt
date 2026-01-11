package com.inditex.pricing.domain.model

@JvmInline
value class CurrencyCode(val value: String) {

    companion object {
        fun of(raw: String): CurrencyCode {
            val normalized = raw.trim().uppercase()
            require(normalized.matches(Regex("^[A-Z]{3}\$"))) { "currencyCode must be a valid ISO 4217 code.." }
            return CurrencyCode(normalized)
        }
    }

    override fun toString(): String = value
}