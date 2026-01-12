package com.inditex.pricing.infrastructure.outgoing.persistence

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import com.inditex.pricing.infrastructure.outgoing.persistence.entity.PriceRuleEntity
import com.inditex.pricing.infrastructure.outgoing.persistence.repository.PriceRuleJpaRepository
import java.time.LocalDateTime
import org.springframework.data.jpa.repository.JpaRepository

class PriceRuleJpaAdapter(
    private val jpaRepository: PriceRuleJpaRepository
) : PriceRuleRepository {

    override fun findTopApplicablePriceRule(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime
    ): PriceRule? {
        val entities = (jpaRepository as JpaRepository<PriceRuleEntity, Long>)
            .findAll().filter {
                it.brandId == brandId.value &&
                it.productId == productId.value &&
                it.startDate <= applicationDate &&
                it.endDate >= applicationDate
            }.sortedByDescending { it.priority }

        val topEntity = entities.firstOrNull() ?: return null

        return com.inditex.pricing.infrastructure.outgoing.persistence.mapper.PriceRuleEntityMapper.toDomain(topEntity)
    }
}