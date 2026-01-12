package com.inditex.pricing.domain.model

import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class MoneyTest {

    private val eur = CurrencyCode.of("EUR")

    @Test
    fun `allows zero amount`() {
        assertDoesNotThrow {
            Money.of(BigDecimal.ZERO, eur)
        }
    }

    @Test
    fun `rejects negative amounts`() {
        assertThrows(IllegalArgumentException::class.java) {
            Money.of(BigDecimal("-0.01"), eur)
        }
    }

    @Test
    fun `scales amounts to two decimals`() {
        val money = Money.of(BigDecimal("35.5"), eur)

        assertEquals(BigDecimal("35.50"), money.amount)
    }

    @Test
    fun `rounds up when third decimal is greater than five`() {
        val money = Money.of(BigDecimal("10.126"), eur)

        assertEquals(BigDecimal("10.13"), money.amount)
    }

    @Test
    fun `rounds up when third decimal is exactly five`() {
        val money = Money.of(BigDecimal("10.125"), eur)

        assertEquals(BigDecimal("10.13"), money.amount)
    }

    @Test
    fun `rounds down when third decimal is less than five`() {
        val money = Money.of(BigDecimal("10.124"), eur)

        assertEquals(BigDecimal("10.12"), money.amount)
    }

    @Test
    fun `keeps currency code`() {
        val money = Money.of(BigDecimal("20"), eur)

        assertEquals("EUR", money.currency.value)
    }
}
