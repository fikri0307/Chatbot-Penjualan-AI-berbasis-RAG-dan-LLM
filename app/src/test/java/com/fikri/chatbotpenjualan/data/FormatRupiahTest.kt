package com.fikri.chatbotpenjualan.data

import org.junit.Assert.assertEquals
import org.junit.Test

class FormatRupiahTest {

    @Test
    fun formatRupiah_matchesReferenceFormat() {
        assertEquals("Rp 0", formatRupiah(0))
        assertEquals("Rp 18.000", formatRupiah(18_000))
        assertEquals("Rp 429.000", formatRupiah(429_000))
        assertEquals("Rp 1.250.000", formatRupiah(1_250_000L))
    }
}
