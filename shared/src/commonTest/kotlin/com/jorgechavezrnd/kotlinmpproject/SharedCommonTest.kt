package com.jorgechavezrnd.kotlinmpproject

import kotlin.test.Test
import kotlin.test.assertEquals

class SharedCommonTest {
    @Test
    fun example() {
        assertEquals(3, 1 + 2)
    }

    @Test
    fun myFirstTest() {
        // Given
        val x = 5
        val y = 10

        // When
        val result = x + y

        // Then
        assertEquals(15, result)
    }
}
