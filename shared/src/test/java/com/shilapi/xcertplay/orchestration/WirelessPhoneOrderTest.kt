package com.shilapi.xcertplay.orchestration

import org.junit.Assert.assertEquals
import org.junit.Test

class WirelessPhoneOrderTest {
    private val phones = listOf("C", "A", "B")

    @Test
    fun lastUsedPhoneGoesFirstWhenNoneIsConnected() {
        assertEquals(listOf("C", "A", "B"), orderWirelessCandidates(phones, emptySet(), "C"))
    }

    @Test
    fun connectedPhoneBeatsLastUsed() {
        assertEquals(listOf("B", "C", "A"), orderWirelessCandidates(phones, setOf("B"), "C"))
    }

    @Test
    fun forgottenLastUsedPhoneIsIgnored() {
        assertEquals(listOf("A", "B", "C"), orderWirelessCandidates(phones, emptySet(), "Z"))
    }
}
