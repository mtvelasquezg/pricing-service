package com.inditex.pricing.infrastructure.outgoing.persistence.repository

import com.inditex.pricing.infrastructure.outgoing.persistence.entity.PriceRuleEntity
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import java.math.BigDecimal
import java.time.LocalDateTime

@DataJpaTest
class PriceRuleJpaRepositoryTest(
    @Autowired private val repository: PriceRuleJpaRepository,
) {
    @BeforeEach
    fun clearDatabase() {
        repository.deleteAll()
    }

    @Test
    fun `findApplicable returns only matching brand and product`() {
        repository.saveAll(
            listOf(
                priceRuleEntity(brandId = 1L, productId = 35455L),
                priceRuleEntity(brandId = 2L, productId = 35455L),
                priceRuleEntity(brandId = 1L, productId = 99999L),
            ),
        )

        val result =
            repository.findApplicable(
                brandId = 1L,
                productId = 35455L,
                applicationDate = LocalDateTime.of(2020, 6, 14, 16, 0, 0),
            )

        assertEquals(1, result.size)
        assertEquals(1L, result.first().brandId)
        assertEquals(35455L, result.first().productId)
    }

    @Test
    fun `findApplicable excludes rules outside date range`() {
        repository.save(
            priceRuleEntity(
                start = "2020-06-14T00:00:00",
                end = "2020-06-14T10:00:00",
            ),
        )

        val result =
            repository.findApplicable(
                brandId = 1L,
                productId = 35455L,
                applicationDate = LocalDateTime.of(2020, 6, 14, 10, 0, 1),
            )

        assertTrue(result.isEmpty())
    }

    @Test
    fun `findApplicable orders by priority descending`() {
        repository.saveAll(
            listOf(
                priceRuleEntity(priority = 0),
                priceRuleEntity(priority = 2),
                priceRuleEntity(priority = 1),
            ),
        )

        val result =
            repository.findApplicable(
                brandId = 1L,
                productId = 35455L,
                applicationDate = LocalDateTime.of(2020, 6, 14, 16, 0, 0),
            )

        assertEquals(listOf(2, 1, 0), result.map { it.priority })
    }

    private fun priceRuleEntity(
        brandId: Long = 1L,
        productId: Long = 35455L,
        priority: Int = 0,
        start: String = "2020-06-14T00:00:00",
        end: String = "2020-12-31T23:59:59",
    ): PriceRuleEntity =
        PriceRuleEntity(
            brandId = brandId,
            productId = productId,
            priceList = 1L,
            priority = priority,
            startDate = LocalDateTime.parse(start),
            endDate = LocalDateTime.parse(end),
            price = BigDecimal("35.50"),
            curr = "EUR",
        )
}
