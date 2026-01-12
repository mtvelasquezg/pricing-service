package com.inditex.pricing.domain.model

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.time.LocalDateTime

class PriceRuleTest {
    private val brandId = BrandId(1)
    private val productId = ProductId(35455)
    private val priceListId = PriceListId(1)
    private val money = Money.of(BigDecimal("35.50"), CurrencyCode.of("EUR"))

    private val start = LocalDateTime.of(2020, 6, 14, 0, 0, 0)
    private val end = LocalDateTime.of(2020, 6, 14, 23, 59, 59)
    private val timeRange = TimeRange(start, end)

    private val priceRule =
        PriceRule(
            brandId = brandId,
            productId = productId,
            priceListId = priceListId,
            priority = 1,
            timeRange = timeRange,
            money = money,
        )

    @Test
    fun `applies when moment is inside time range`() {
        val moment = LocalDateTime.of(2020, 6, 14, 10, 0, 0)

        assertTrue(priceRule.appliesAt(moment))
    }

    @Test
    fun `does not apply when moment is before time range`() {
        val moment = start.minusSeconds(1)

        assertFalse(priceRule.appliesAt(moment))
    }

    @Test
    fun `does not apply when moment is after time range`() {
        val moment = end.plusSeconds(1)

        assertFalse(priceRule.appliesAt(moment))
    }

    @Test
    fun `priority must be zero or positive`() {
        assertThrows(IllegalArgumentException::class.java) {
            PriceRule(
                brandId,
                productId,
                priceListId,
                priority = -1,
                timeRange,
                money,
            )
        }
    }
}
