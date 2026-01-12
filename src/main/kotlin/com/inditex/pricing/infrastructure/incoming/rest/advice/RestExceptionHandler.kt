package com.inditex.pricing.infrastructure.incoming.rest.advice

import com.inditex.pricing.domain.exceptions.PriceNotFoundException
import io.micrometer.core.instrument.MeterRegistry
import jakarta.validation.ConstraintViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class RestExceptionHandler(
    private val meterRegistry: MeterRegistry,
) {
    @ExceptionHandler(PriceNotFoundException::class)
    fun handlePriceNotFound(ex: PriceNotFoundException): ResponseEntity<ApiErrorResponse> {
        meterRegistry.counter("pricing.requests", "result", "not_found").increment()
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiErrorResponse(ex.message ?: "Price not found"))
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolation(ex: ConstraintViolationException): ResponseEntity<ApiErrorResponse> {
        meterRegistry.counter("pricing.requests", "result", "validation_error").increment()
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiErrorResponse(ex.message ?: "Invalid request"))
    }
}
