package com.inditex.pricing.domain.model

import java.time.LocalDateTime

data class TimeRange(
    val start: LocalDateTime,
    val end: LocalDateTime
) {
    init {
        require(!end.isBefore(start)) { "end date must be equal or after start date" }
    }

    fun contains(moment: LocalDateTime): Boolean =
        !moment.isBefore(start) && !moment.isAfter(end)

    override fun toString(): String = "From $start to $end"
}