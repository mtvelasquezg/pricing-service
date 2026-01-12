package com.inditex.pricing.domain.model

import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import java.time.LocalDateTime

class TimeRangeTest {
    private val start = LocalDateTime.of(2026, 1, 13, 0, 0, 0)
    private val end = LocalDateTime.of(2026, 1, 13, 23, 59, 59)

    @Test
    fun `allows same start and end date`() {
        assertDoesNotThrow {
            TimeRange(start, start)
        }
    }

    @Test
    fun `allows end date after start date`() {
        assertDoesNotThrow {
            TimeRange(start, end)
        }
    }

    @Test
    fun `throws exception if end date is before start date`() {
        assertThrows(IllegalArgumentException::class.java) {
            TimeRange(end, start)
        }
    }

    @Test
    fun `contains start date`() {
        val timeRange = TimeRange(start, end)
        assert(timeRange.contains(start))
    }

    @Test
    fun `contains end date`() {
        val timeRange = TimeRange(start, end)
        assert(timeRange.contains(end))
    }

    @Test
    fun `does not contain before start date`() {
        val timeRange = TimeRange(start, end)
        val beforeStart = start.minusSeconds(1)
        assert(!timeRange.contains(beforeStart))
    }

    @Test
    fun `does not contain after end date`() {
        val timeRange = TimeRange(start, end)
        val afterEnd = end.plusSeconds(1)
        assert(!timeRange.contains(afterEnd))
    }
}
