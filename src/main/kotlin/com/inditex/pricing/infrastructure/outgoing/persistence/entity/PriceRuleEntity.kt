package com.inditex.pricing.infrastructure.outgoing.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "price_rules")
class PriceRuleEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(name = "brand_id", nullable = false)
    val brandId: Long,

    @Column(name = "product_id", nullable = false)
    val productId: Long,

    @Column(name = "price_list", nullable = false)
    val priceList: Long,

    @Column(name = "priority", nullable = false)
    val priority: Int,

    @Column(name = "start_date", nullable = false)
    val startDate: LocalDateTime,

    @Column(name = "end_date", nullable = false)
    val endDate: LocalDateTime,

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    val price: BigDecimal,

    @Column(name = "curr", nullable = false, length = 3)
    val curr: String,
)
