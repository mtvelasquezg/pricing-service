package com.inditex.pricing.application.usecase

import com.inditex.pricing.domain.exceptions.PriceNotFoundException
import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.CurrencyCode
import com.inditex.pricing.domain.model.Money
import com.inditex.pricing.domain.model.PriceListId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.model.TimeRange
import com.inditex.pricing.domain.ports.input.GetApplicablePriceQuery
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import com.inditex.pricing.domain.service.PriceSelectionService
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import java.math.BigDecimal
import java.time.LocalDateTime

class GetApplicablePriceServiceTest {
    private val repository: PriceRuleRepository = mock()
    private val service = GetApplicablePriceService(repository, PriceSelectionService())

    private val brandId = BrandId(1L)
    private val productId = ProductId(35455L)
    private val applicationDate = LocalDateTime.of(2026, 1, 13, 0, 0, 0)

    @Test
    fun `returns applicable price rule when found`() {
        val rule =
            PriceRule(
                brandId = brandId,
                productId = productId,
                priceListId = PriceListId(1),
                priority = 0,
                timeRange =
                    TimeRange(
                        start = LocalDateTime.of(2026, 1, 13, 0, 0, 0),
                        end = LocalDateTime.of(2026, 1, 13, 23, 59, 59),
                    ),
                money = Money.of(BigDecimal("35.50"), CurrencyCode.of("EUR")),
            )

        whenever(repository.findApplicablePriceRules(brandId, productId, applicationDate)).thenReturn(listOf(rule))

        val result =
            service.getApplicablePrice(
                GetApplicablePriceQuery(
                    brandId = brandId.value,
                    productId = productId.value,
                    applicationDate = applicationDate,
                ),
            )

        assertEquals(rule, result)
    }

    @Test
    fun `throws PriceNotFoundException when no rule found`() {
        whenever(repository.findApplicablePriceRules(brandId, productId, applicationDate)).thenReturn(emptyList())

        assertThrows(PriceNotFoundException::class.java) {
            service.getApplicablePrice(
                GetApplicablePriceQuery(
                    brandId = brandId.value,
                    productId = productId.value,
                    applicationDate = applicationDate,
                ),
            )
        }
    }
}
