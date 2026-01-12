package com.inditex.pricing.domain.service

import com.inditex.pricing.domain.model.PriceRule
import java.time.LocalDateTime

interface PriceSelectionPort {
    fun selectApplicable(
        rules: List<PriceRule>,
        applicationDate: LocalDateTime,
    ): PriceRule?
}
