package com.inditex.pricing.infrastructure.incoming.rest

import com.inditex.pricing.domain.ports.input.GetApplicablePriceQuery
import com.inditex.pricing.domain.ports.input.GetApplicablePriceUseCase
import com.inditex.pricing.infrastructure.incoming.rest.dto.PriceResponseDto
import com.inditex.pricing.infrastructure.incoming.rest.mapper.PriceResponseMapper
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Timer
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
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
    @Operation(summary = "Get applicable price", description = "Returns the price rule that applies to a product at a given date.")
    fun getApplicablePrice(
        @RequestParam("applicationDate")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        @NotNull
        @Parameter(example = "2020-06-14T10:00:00")
        applicationDate: LocalDateTime,
        @RequestParam("productId")
        @Positive
        @Parameter(example = "35455")
        productId: Long,
        @RequestParam("brandId")
        @Positive
        @Parameter(example = "1")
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
