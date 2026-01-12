package com.inditex.pricing.infrastructure.incoming.rest

import org.hamcrest.Matchers.closeTo
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get

@SpringBootTest
@AutoConfigureMockMvc
class PriceControllerTest(
    @Autowired private val mockMvc: MockMvc,
) {
    @Test
    fun `test 1 - 2020-06-14 10-00 for product 35455 and brand 1`() {
        assertPrice(
            applicationDate = "2020-06-14T10:00:00",
            priceListId = 1,
            startDate = "2020-06-14T00:00:00",
            endDate = "2020-12-31T23:59:59",
            price = 35.50,
        )
    }

    @Test
    fun `test 2 - 2020-06-14 16-00 for product 35455 and brand 1`() {
        assertPrice(
            applicationDate = "2020-06-14T16:00:00",
            priceListId = 2,
            startDate = "2020-06-14T15:00:00",
            endDate = "2020-06-14T18:30:00",
            price = 25.45,
        )
    }

    @Test
    fun `test 3 - 2020-06-14 21-00 for product 35455 and brand 1`() {
        assertPrice(
            applicationDate = "2020-06-14T21:00:00",
            priceListId = 1,
            startDate = "2020-06-14T00:00:00",
            endDate = "2020-12-31T23:59:59",
            price = 35.50,
        )
    }

    @Test
    fun `test 4 - 2020-06-15 10-00 for product 35455 and brand 1`() {
        assertPrice(
            applicationDate = "2020-06-15T10:00:00",
            priceListId = 3,
            startDate = "2020-06-15T00:00:00",
            endDate = "2020-06-15T11:00:00",
            price = 30.50,
        )
    }

    @Test
    fun `test 5 - 2020-06-16 21-00 for product 35455 and brand 1`() {
        assertPrice(
            applicationDate = "2020-06-16T21:00:00",
            priceListId = 4,
            startDate = "2020-06-15T16:00:00",
            endDate = "2020-12-31T23:59:59",
            price = 38.95,
        )
    }

    @Test
    fun `returns 404 when no price is found`() {
        mockMvc.get("/prices") {
            param("applicationDate", "2020-06-14T10:00:00")
            param("productId", "99999")
            param("brandId", "1")
        }
            .andExpect {
                status { isNotFound() }
                jsonPath("$.message") { exists() }
            }
    }

    @Test
    fun `returns 400 when productId is invalid`() {
        mockMvc.get("/prices") {
            param("applicationDate", "2020-06-14T10:00:00")
            param("productId", "0")
            param("brandId", "1")
        }
            .andExpect {
                status { isBadRequest() }
            }
    }

    @Test
    fun `returns 400 when brandId is invalid`() {
        mockMvc.get("/prices") {
            param("applicationDate", "2020-06-14T10:00:00")
            param("productId", "35455")
            param("brandId", "-1")
        }
            .andExpect {
                status { isBadRequest() }
            }
    }

    private fun assertPrice(
        applicationDate: String,
        priceListId: Long,
        startDate: String,
        endDate: String,
        price: Double,
    ) {
        mockMvc.get("/prices") {
            param("applicationDate", applicationDate)
            param("productId", "35455")
            param("brandId", "1")
        }
            .andExpect {
                status { isOk() }
                jsonPath("$.productId") { value(35455) }
                jsonPath("$.brandId") { value(1) }
                jsonPath("$.priceListId") { value(priceListId) }
                jsonPath("$.startDate") { value(startDate) }
                jsonPath("$.endDate") { value(endDate) }
                jsonPath("$.price") { value(closeTo(price, 0.001)) }
                jsonPath("$.currency") { value("EUR") }
            }
    }
}
