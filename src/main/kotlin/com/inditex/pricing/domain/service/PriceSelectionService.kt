package com.inditex.pricing.domain.service

import com.inditex.pricing.domain.model.PriceRule
import java.time.LocalDateTime

class PriceSelectionService : PriceSelectionPort {
    override fun selectApplicable(
        rules: List<PriceRule>,
        applicationDate: LocalDateTime,
    ): PriceRule? =
        rules.asSequence()
            .filter { it.appliesAt(applicationDate) }
            .maxByOrNull { it.priority }
}
