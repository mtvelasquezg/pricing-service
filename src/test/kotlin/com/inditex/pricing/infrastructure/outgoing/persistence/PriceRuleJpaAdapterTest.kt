package com.inditex.pricing.infrastructure.outgoing.persistence

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.infrastructure.outgoing.persistence.entity.PriceRuleEntity
import com.inditex.pricing.infrastructure.outgoing.persistence.repository.PriceRuleJpaRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.context.annotation.Import
import java.math.BigDecimal
import java.time.LocalDateTime

@DataJpaTest
@Import(PriceRuleJpaAdapter::class)
class PriceRuleJpaAdapterTest(
    @Autowired private val adapter: PriceRuleJpaAdapter,
    @Autowired private val repository: PriceRuleJpaRepository,
) {
    @BeforeEach
    fun clearDatabase() {
        repository.deleteAll()
    }

    @Test
    fun `returns applicable rules ordered by priority`() {
        repository.saveAll(
            listOf(
                priceRuleEntity(
                    priority = 0,
                    start = "2020-06-14T00:00:00",
                    end = "2020-12-31T23:59:59",
                ),
                priceRuleEntity(
                    priority = 1,
                    start = "2020-06-14T15:00:00",
                    end = "2020-06-14T18:30:00",
                ),
            ),
        )

        val result =
            adapter.findApplicablePriceRules(
                BrandId(1L),
                ProductId(35455L),
                LocalDateTime.of(2020, 6, 14, 16, 0, 0),
            )

        assertEquals(2, result.size)
        assertEquals(1, result[0].priority)
        assertEquals(0, result[1].priority)
    }

    @Test
    fun `returns empty list when no rules apply`() {
        repository.save(
            priceRuleEntity(
                priority = 0,
                start = "2020-06-14T00:00:00",
                end = "2020-06-14T10:00:00",
            ),
        )

        val result =
            adapter.findApplicablePriceRules(
                BrandId(1L),
                ProductId(35455L),
                LocalDateTime.of(2020, 6, 14, 10, 0, 1),
            )

        assertTrue(result.isEmpty())
    }

    private fun priceRuleEntity(
        priority: Int,
        start: String,
        end: String,
    ): PriceRuleEntity =
        PriceRuleEntity(
            brandId = 1L,
            productId = 35455L,
            priceList = 1L,
            priority = priority,
            startDate = LocalDateTime.parse(start),
            endDate = LocalDateTime.parse(end),
            price = BigDecimal("35.50"),
            curr = "EUR",
        )
}
