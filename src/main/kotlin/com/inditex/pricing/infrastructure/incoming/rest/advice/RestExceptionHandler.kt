package com.inditex.pricing.infrastructure.incoming.rest.advice

import com.inditex.pricing.domain.exceptions.PriceNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class RestExceptionHandler {

    @ExceptionHandler(PriceNotFoundException::class)
    fun handlePriceNotFound(ex: PriceNotFoundException): ResponseEntity<ApiErrorResponse> =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiErrorResponse(ex.message ?: "Price not found"))
}
