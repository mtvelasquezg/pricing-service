package com.inditex.pricing.domain.service

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.CurrencyCode
import com.inditex.pricing.domain.model.Money
import com.inditex.pricing.domain.model.PriceListId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.model.TimeRange
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.time.LocalDateTime

class PriceSelectionServiceTest {
    private val service = PriceSelectionService()
    private val brandId = BrandId(1L)
    private val productId = ProductId(35455L)
    private val eur = CurrencyCode.of("EUR")

    @Test
    fun `returns highest priority among applicable rules`() {
        val applicationDate = LocalDateTime.of(2020, 6, 14, 16, 0, 0)
        val lowPriority = priceRule(priority = 0, start = "2020-06-14T00:00:00", end = "2020-12-31T23:59:59")
        val highPriority = priceRule(priority = 1, start = "2020-06-14T15:00:00", end = "2020-06-14T18:30:00")

        val result = service.selectApplicable(listOf(lowPriority, highPriority), applicationDate)

        assertEquals(highPriority, result)
    }

    @Test
    fun `ignores rules outside the application date`() {
        val applicationDate = LocalDateTime.of(2020, 6, 14, 10, 0, 0)
        val outOfRange = priceRule(priority = 1, start = "2020-06-15T00:00:00", end = "2020-06-15T11:00:00")

        val result = service.selectApplicable(listOf(outOfRange), applicationDate)

        assertNull(result)
    }

    @Test
    fun `returns null when list is empty`() {
        val applicationDate = LocalDateTime.of(2020, 6, 14, 10, 0, 0)

        val result = service.selectApplicable(emptyList(), applicationDate)

        assertNull(result)
    }

    private fun priceRule(
        priority: Int,
        start: String,
        end: String,
    ): PriceRule =
        PriceRule(
            brandId = brandId,
            productId = productId,
            priceListId = PriceListId(1L),
            priority = priority,
            timeRange = TimeRange(LocalDateTime.parse(start), LocalDateTime.parse(end)),
            money = Money.of(BigDecimal("35.50"), eur),
        )
}
