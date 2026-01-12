package com.inditex.pricing.infrastructure.incoming.rest

import com.inditex.pricing.domain.ports.input.GetApplicablePriceQuery
import com.inditex.pricing.domain.ports.input.GetApplicablePriceUseCase
import com.inditex.pricing.infrastructure.incoming.rest.dto.PriceResponseDto
import com.inditex.pricing.infrastructure.incoming.rest.mapper.PriceResponseMapper
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Timer
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
@Validated
@RequestMapping("/prices")
class PriceController(
    private val getApplicablePriceUseCase: GetApplicablePriceUseCase,
    private val meterRegistry: MeterRegistry,
) {
    @GetMapping
    fun getApplicablePrice(
        @RequestParam("applicationDate")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        @NotNull
        applicationDate: LocalDateTime,
        @RequestParam("productId")
        @Positive
        productId: Long,
        @RequestParam("brandId")
        @Positive
        brandId: Long,
    ): PriceResponseDto {
        val sample = Timer.start(meterRegistry)
        return try {
            val result =
                getApplicablePriceUseCase.getApplicablePrice(
                    GetApplicablePriceQuery(
                        brandId = brandId,
                        productId = productId,
                        applicationDate = applicationDate,
                    ),
                )

            meterRegistry.counter("pricing.requests", "result", "success").increment()

            PriceResponseMapper.toDto(result)
        } finally {
            sample.stop(meterRegistry.timer("pricing.request.duration"))
        }
    }
}
