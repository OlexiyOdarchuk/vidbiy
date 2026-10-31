package ua.vidbiy

import org.junit.Assert.assertEquals
import org.junit.Test

class AlarmSchedulerTest {
    private val minute = 60_000L
    private val hour = 60 * minute
    private val day = 24 * hour

    @Test
    fun untilMinutesAndHours() {
        assertEquals("30 хв", AlarmScheduler.describeUntil(30 * minute, 0))
        assertEquals("8 год", AlarmScheduler.describeUntil(8 * hour, 0))
        assertEquals("8 год 30 хв", AlarmScheduler.describeUntil(8 * hour + 30 * minute, 0))
    }

    @Test
    fun untilRoundsUpToMinute() {
        assertEquals("1 хв", AlarmScheduler.describeUntil(1, 0))
        assertEquals("1 год", AlarmScheduler.describeUntil(hour - 30_000, 0))
        assertEquals("2 хв", AlarmScheduler.describeUntil(minute + 1, 0))
    }

    @Test
    fun untilDays() {
        assertEquals("1 день", AlarmScheduler.describeUntil(day, 0))
        assertEquals("2 дні 5 год", AlarmScheduler.describeUntil(2 * day + 5 * hour, 0))
        assertEquals("4 дні 1 год 5 хв", AlarmScheduler.describeUntil(4 * day + hour + 5 * minute, 0))
        assertEquals("7 днів", AlarmScheduler.describeUntil(7 * day, 0))
    }
}
