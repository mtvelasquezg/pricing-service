package com.inditex.pricing.infrastructure.outgoing.persistence

import com.inditex.pricing.domain.model.BrandId
import com.inditex.pricing.domain.model.PriceRule
import com.inditex.pricing.domain.model.ProductId
import com.inditex.pricing.domain.ports.output.PriceRuleRepository
import com.inditex.pricing.infrastructure.outgoing.persistence.mapper.PriceRuleEntityMapper
import com.inditex.pricing.infrastructure.outgoing.persistence.repository.PriceRuleJpaRepository
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
class PriceRuleJpaAdapter(
    private val jpaRepository: PriceRuleJpaRepository,
) : PriceRuleRepository {
    override fun findApplicablePriceRules(
        brandId: BrandId,
        productId: ProductId,
        applicationDate: LocalDateTime,
    ): List<PriceRule> =
        jpaRepository.findApplicable(brandId.value, productId.value, applicationDate)
            .map(PriceRuleEntityMapper::toDomain)
}
