package ua.vidbiy

import org.junit.Assert.assertEquals
import org.junit.Test

class AlarmsTest {
    private val off = listOf(1, 2, 3).map { Alarm(id = it, enabled = false) }

    private fun enabled(alarms: List<Alarm>) = alarms.filter { it.enabled }.map { it.id }

    @Test
    fun switchRestoresLastEnabled() {
        assertEquals(listOf(2), enabled(switchOn(off, listOf(2))))
        assertEquals(listOf(1, 3), enabled(switchOn(off, listOf(1, 3))))
    }

    @Test
    fun switchWithoutHistoryEnablesNewestOnly() {
        assertEquals(listOf(3), enabled(switchOn(off, emptyList())))
        assertEquals(listOf(3), enabled(switchOn(off, listOf(9))))
    }

    @Test
    fun switchOnEmptyList() {
        assertEquals(emptyList<Alarm>(), switchOn(emptyList(), listOf(1)))
    }
}
