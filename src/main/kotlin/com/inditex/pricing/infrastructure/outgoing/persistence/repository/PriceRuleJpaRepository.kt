package com.inditex.pricing.infrastructure.outgoing.persistence.repository

import com.inditex.pricing.infrastructure.outgoing.persistence.entity.PriceRuleEntity
import java.time.LocalDateTime
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface PriceRuleJpaRepository : JpaRepository<PriceRuleEntity, Long> {

    @Query(
        """
        SELECT pr
        FROM PriceRuleEntity pr
        WHERE pr.brandId = :brandId
          AND pr.productId = :productId
          AND pr.startDate <= :applicationDate
          AND pr.endDate >= :applicationDate
        ORDER BY pr.priority DESC
        """
    )
    fun findApplicable(
        @Param("brandId") brandId: Long,
        @Param("productId") productId: Long,
        @Param("applicationDate") applicationDate: LocalDateTime,
    ): List<PriceRuleEntity>
}