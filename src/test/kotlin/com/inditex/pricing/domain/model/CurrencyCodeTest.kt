package com.inditex.pricing.domain.model

import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class CurrencyCodeTest {
    @Test
    fun `accepts valid 3-letter currency codes`() {
        assertDoesNotThrow { CurrencyCode.of("EUR") }
        assertDoesNotThrow { CurrencyCode.of("USD") }
    }

    @Test
    fun `rejects invalid currency codes`() {
        assertThrows(IllegalArgumentException::class.java) { CurrencyCode.of("") }
        assertThrows(IllegalArgumentException::class.java) { CurrencyCode.of("EURO") }
        assertThrows(IllegalArgumentException::class.java) { CurrencyCode.of("E1R") }
        assertThrows(IllegalArgumentException::class.java) { CurrencyCode.of("€€€") }
    }

    @Test
    fun `normalizes currency to uppercase in toString`() {
        val eur = CurrencyCode.of("eur")

        assertEquals("EUR", eur.toString())
    }
}
