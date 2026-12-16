package day01

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    @Test
    fun parsesOneNumberPerLine() {
        assertEquals(listOf(57L, 57L, 55L), parseInput("57\n57\n55\n"))
    }
}
