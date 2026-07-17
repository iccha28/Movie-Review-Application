package com.example.moviereviewapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationTest {

    private val calculation = Calculation()

    @Test
    fun testAdd() {
        val result = calculation.add(2, 3)
        assertEquals(5, result)
    }

    @Test
    fun testSub() {
        val result = calculation.sub(10, 4)
        assertEquals(6, result)
    }
}
