package com.example.justtesting

import org.junit.Assert.assertTrue
import org.junit.Test

class CardIntegrationTest {

    @Test
    fun testCardDataMatches() {
        val names = arrayOf("T-Rex", "Triceratops", "Velociraptor", "Stegosaurus", "Brachiosaurus", "Pterodactyl")
        val ratings = arrayOf(5, 4, 5, 3, 4, 4)

        for (i in names.indices) {
            assertTrue(names[i].isNotEmpty())
            assertTrue(ratings[i] in 0..5)
        }
    }
}