package com.example.justtesting

import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class RandomizerTest {

    @Test
    fun testRandomIndexIsDifferent() {
        val size = 6
        val currentIndex = 2

        var newIndex: Int
        do {
            newIndex = Random.nextInt(size)
        } while (newIndex == currentIndex)

        assertTrue(newIndex != currentIndex)
    }
}