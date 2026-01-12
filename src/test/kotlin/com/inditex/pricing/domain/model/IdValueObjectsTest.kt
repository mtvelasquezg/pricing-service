package com.inditex.pricing.domain.model

import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class IdValueObjectsTest {

    @Test
    fun `BrandId must be positive`() {
        assertThrows(IllegalArgumentException::class.java) { BrandId(0) }
        assertThrows(IllegalArgumentException::class.java) { BrandId(-1) }
        assertDoesNotThrow { BrandId(1) }
    }

    @Test
    fun `ProductId must be positive`() {
        assertThrows(IllegalArgumentException::class.java) { ProductId(0) }
        assertThrows(IllegalArgumentException::class.java) { ProductId(-10) }
        assertDoesNotThrow { ProductId(35455) }
    }

    @Test
    fun `PriceListId must be positive`() {
        assertThrows(IllegalArgumentException::class.java) { PriceListId(0) }
        assertThrows(IllegalArgumentException::class.java) { PriceListId(-2) }
        assertDoesNotThrow { PriceListId(1) }
    }
}
