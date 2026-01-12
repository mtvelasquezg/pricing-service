package com.inditex.pricing.domain.exceptions

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.ProductId
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.time.LocalDateTime

class PriceNotFoundExceptionTest {

    @Test
    fun `exception message should contain business context`() {
        val brandId = BrandId(1)
        val productId = ProductId(35455)
        val applicationDate = LocalDateTime.of(2020, 6, 14, 10, 0)

        val exception = PriceNotFoundException(brandId, productId, applicationDate)

        val message = exception.message ?: ""

        assertTrue(message.contains("35455"))
        assertTrue(message.contains("1"))
        assertTrue(message.contains("2020-06-14"))
    }
}
