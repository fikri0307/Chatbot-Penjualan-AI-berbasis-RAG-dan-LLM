package com.fikri.chatbotpenjualan.data

import java.text.DecimalFormatSymbols
import java.text.NumberFormat
import java.util.Locale

private val IndonesiaLocale: Locale = Locale.forLanguageTag("id-ID")

/**
 * Memformat nominal ke format Rupiah Indonesia sesuai referensi desain (`Rp 1.250.000`,
 * dengan spasi setelah `Rp`, pemisah ribuan titik, dan tanpa `,00`).
 */
fun formatRupiah(nominal: Long): String {
    val formatter = (NumberFormat.getNumberInstance(IndonesiaLocale) as? java.text.DecimalFormat)?.apply {
        isGroupingUsed = true
        maximumFractionDigits = 0
        decimalFormatSymbols = DecimalFormatSymbols(IndonesiaLocale).apply {
            groupingSeparator = '.'
            decimalSeparator = ','
        }
    } ?: NumberFormat.getNumberInstance(IndonesiaLocale).apply {
        isGroupingUsed = true
        maximumFractionDigits = 0
    }
    return "Rp ${formatter.format(nominal)}"
}

/**
 * Overload praktis untuk nominal bertipe [Int].
 */
fun formatRupiah(nominal: Int): String = formatRupiah(nominal.toLong())
